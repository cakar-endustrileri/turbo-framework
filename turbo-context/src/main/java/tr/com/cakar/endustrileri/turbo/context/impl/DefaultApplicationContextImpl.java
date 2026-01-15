package tr.com.cakar.endustrileri.turbo.context.impl;

import tr.com.cakar.endustrileri.turbo.context.ApplicationContext;
import tr.com.cakar.endustrileri.turbo.context.bean.factory.BeanFactory;
import tr.com.cakar.endustrileri.turbo.context.bean.factory.impl.ClassBasedBeanFactory;
import tr.com.cakar.endustrileri.turbo.context.bean.factory.impl.ConfigurationBasedBeanFactory;
import tr.com.cakar.endustrileri.turbo.context.bean.factory.impl.MethodBasedBeanFactory;
import tr.com.cakar.endustrileri.turbo.context.bean.factory.impl.ResourceBasedBeanFactory;
import tr.com.cakar.endustrileri.turbo.context.container.bean.BeanContainer;
import tr.com.cakar.endustrileri.turbo.context.container.bean.ReadOnlyBeanContainer;
import tr.com.cakar.endustrileri.turbo.context.container.bean.impl.DefaultBeanContainerImpl;
import tr.com.cakar.endustrileri.turbo.context.container.meta.BeanMetaContainer;
import tr.com.cakar.endustrileri.turbo.context.container.meta.impl.DefaultBeanMetaContainerImpl;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults.DefaultDependencyTypes;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults.ExpressionBasedBeanDependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults.NameBasedBeanDependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults.TypeBasedBeanDependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.BeanMetaReader;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.defults.AtBeanMetadataReader;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.defults.AtConfigurationMetadataReader;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.BeanType;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanExpressionResolver;
import tr.com.cakar.endustrileri.turbo.reflections.packages.PackageManager;
import tr.com.cakar.endustrileri.turbo.utils.ObjectUtils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DefaultApplicationContextImpl implements ApplicationContext {

    private final String[] basePackages;
    private final PackageManager packageManager;
    private final Set<BeanMetaReader> readers;
    private final BeanMetaContainer beanMetaContainer;
    private final BeanContainer beanContainer;
    private final Map<BeanType, BeanFactory> beanFactoryMappedByBeanType;


    public DefaultApplicationContextImpl(
            String[] basePackages,
            Set<BeanMetaReader> extraReaders
    ) throws Exception {
        this.basePackages = basePackages;
        this.packageManager = PackageManager.of(basePackages);
        this.readers = new HashSet<>();
        this.beanMetaContainer = new DefaultBeanMetaContainerImpl();
        this.beanContainer = new DefaultBeanContainerImpl();
        this.beanFactoryMappedByBeanType = new HashMap<>();

        //Default Readers
        readers.add(AtBeanMetadataReader.of(packageManager));
        readers.add(AtConfigurationMetadataReader.of(packageManager));
        if (ObjectUtils.isNotEmpty(extraReaders)) {
            readers.addAll(extraReaders);
        }

        //Default Bean Factories
        registerFactory(new ClassBasedBeanFactory());
        registerFactory(new MethodBasedBeanFactory());
        registerFactory(new ConfigurationBasedBeanFactory());
        registerFactory(new ResourceBasedBeanFactory());

    }

    private void registerFactory(BeanFactory beanFactory) {
        this.beanFactoryMappedByBeanType.put(beanFactory.supportedType(), beanFactory);
    }


    private void createContext() {
        readers.forEach(reader -> beanMetaContainer.addAllMeta(reader.readBeanMetas()));
        beanMetaContainer.getAll().forEach(this::createBean);
    }

    private void createBean(BeanMeta beanMeta) {
        if (!beanContainer.isBeanExist(beanMeta.getBeanName())) {
            handleBeanDependencyCreation(beanMeta);
            if (beanFactoryMappedByBeanType.containsKey(beanMeta.getType())) {
                Object bean = beanFactoryMappedByBeanType.get(beanMeta.getType()).createBean(beanMeta, beanContainer);
                if (ObjectUtils.isNotEmpty(bean)) {
                    beanContainer.addBean(beanMeta.getBeanName(), bean);
                }
            }
        }
    }

    private void handleBeanDependencyCreation(BeanMeta beanMeta) {
        beanMeta.getDependencies().forEach(dependency -> {
            DefaultDependencyTypes type = (DefaultDependencyTypes) dependency.getType();
            switch (type) {
                case NAME_BASED -> {
                    createBean(beanMetaContainer.getByName(((NameBasedBeanDependencyMeta) dependency).getName()));
                }
                case COLLECTION_BASED, MAP_BASED -> {
                    Class<?> assignableType = ((TypeBasedBeanDependencyMeta) dependency).getAssignableType();
                    beanMetaContainer.getByType(assignableType).forEach(this::createBean);
                }
                case EXPRESSION_BASED -> {
                    String expression = ((ExpressionBasedBeanDependencyMeta) dependency).getExpression();
                    String name = BeanExpressionResolver.getTargetBeanOfExpression(expression);
                    createBean(beanMetaContainer.getByName(name));
                }
            }
        });
    }


    @Override
    public ReadOnlyBeanContainer start() {
        Long start = System.currentTimeMillis();
        createContext();
        Long end = System.currentTimeMillis();
        System.out.println("Application Context Started At : " + (end - start) + " miliseconds.");
        return this.beanContainer;
    }

}
