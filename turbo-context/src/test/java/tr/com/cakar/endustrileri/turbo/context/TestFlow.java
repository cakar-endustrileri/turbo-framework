package tr.com.cakar.endustrileri.turbo.context;

import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;
import tr.com.cakar.endustrileri.turbo.context.beans.ParentBean;
import tr.com.cakar.endustrileri.turbo.context.beans.configuration.CBean1;
import tr.com.cakar.endustrileri.turbo.context.beans.configuration.CBean2;
import tr.com.cakar.endustrileri.turbo.context.container.bean.BeanContainer;
import tr.com.cakar.endustrileri.turbo.context.container.bean.ReadOnlyBeanContainer;
import tr.com.cakar.endustrileri.turbo.context.container.bean.impl.DefaultBeanContainerImpl;
import tr.com.cakar.endustrileri.turbo.context.container.meta.BeanMetaContainer;
import tr.com.cakar.endustrileri.turbo.context.container.meta.impl.DefaultBeanMetaContainerImpl;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults.ConstructorBasedCreatorMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults.MethodBasedCreatorMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults.*;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.BeanMetaReader;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.defults.AtBeanMetadataReader;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.defults.AtConfigurationMetadataReader;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.defaults.DefaultBeanTypes;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanDependencyResolver;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanExpressionResolver;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;
import tr.com.cakar.endustrileri.turbo.reflections.packages.PackageManager;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class TestFlow {

    public static ReadOnlyBeanContainer applicationContext(String basePackages) throws ClassNotFoundException {
        Long start = System.currentTimeMillis();
        //setup
        PackageManager packageManager = PackageManager.of(basePackages);

        Set<BeanMetaReader> readers = new HashSet<>();
        readers.add(AtBeanMetadataReader.of(packageManager));
        readers.add(AtConfigurationMetadataReader.of(packageManager));

        BeanMetaContainer beanMetaContainer = new DefaultBeanMetaContainerImpl();

        for (BeanMetaReader reader : readers) {
            beanMetaContainer.addAllMeta(reader.readBeanMetas());
        }

        BeanContainer beanContainer = new DefaultBeanContainerImpl();
        beanMetaContainer.getAll().forEach(it -> {
            createBean(beanContainer, beanMetaContainer, it);
        });

        Long end = System.currentTimeMillis();
        System.out.println("Application Context Started At : " + (end - start) + " miliseconds.");
        return beanContainer;
    }

    public static void createBean(
            BeanContainer beanContainer,
            BeanMetaContainer beanMetaContainer,
            BeanMeta beanMeta) {
        if (!beanContainer.isBeanExist(beanMeta.getBeanName())) {
            handleBeanDependencyCreation(beanContainer, beanMetaContainer, beanMeta);
            handleBeanCreation(beanContainer, beanMetaContainer, beanMeta);
        }
    }

    private static void handleBeanDependencyCreation(
            BeanContainer beanContainer,
            BeanMetaContainer beanMetaContainer,
            BeanMeta beanMeta
    ) {
        Set<DependencyMeta> dependencies = beanMeta.getDependencies();
        for (DependencyMeta dependency : dependencies) {
            DefaultDependencyTypes type = (DefaultDependencyTypes) dependency.getType();
            switch (type) {
                case NAME_BASED -> {
                    createBean(beanContainer, beanMetaContainer, beanMetaContainer.getByName(((NameBasedBeanDependencyMeta) dependency).getName()));
                }
                case COLLECTION_BASED, MAP_BASED -> {
                    Class<?> assignableType = ((TypeBasedBeanDependencyMeta) dependency).getAssignableType();
                    beanMetaContainer.getByType(assignableType).forEach(it -> createBean(beanContainer, beanMetaContainer, it));
                }
                case EXPRESSION_BASED -> {
                    String expression = ((ExpressionBasedBeanDependencyMeta) dependency).getExpression();
                    String name = BeanExpressionResolver.getTargetBeanOfExpression(expression);
                    createBean(beanContainer, beanMetaContainer, beanMetaContainer.getByName(name));
                }
            }
        }
    }

    private static void handleBeanCreation(
            BeanContainer beanContainer,
            BeanMetaContainer beanMetaContainer,
            BeanMeta beanMeta
    ) {
        DefaultBeanTypes type = (DefaultBeanTypes) beanMeta.getType();
        switch (type) {
            case CLASS_BASED:
                handleClassBasedBeanCreation(beanContainer, beanMetaContainer, beanMeta, false);
                break;
            case METHOD_BASED:
                handleMethodBasedBeanCreation(beanContainer, beanMetaContainer, beanMeta);
                break;
            case CONFIGURATION_BASED:
                handleClassBasedBeanCreation(beanContainer, beanMetaContainer, beanMeta, true);
                break;
            case RESOURCE_BASED:
                break;
        }
    }

    private static void handleClassBasedBeanCreation(
            BeanContainer beanContainer,
            BeanMetaContainer beanMetaContainer,
            BeanMeta beanMeta,
            boolean proxyFlag
    ) {
        Constructor<?> constructor = ((ConstructorBasedCreatorMeta) beanMeta.getCreator()).getConstructor();
        Parameter[] parameters = constructor.getParameters();
        Object[] parameterValues = new Object[parameters.length];
        for (int i = 0; i < parameters.length; i++) {
            Parameter parameter = parameters[i];
            DependencyMeta dependency = BeanDependencyResolver.getDependencyMeta(parameter);
            parameterValues[i] = findDependencyBean(dependency, beanContainer, beanMetaContainer);
        }
        try {
            Object bean = constructor.newInstance(parameterValues);
            Collection<Field> fields = ClassManager.impl().getFieldsAnnotatedBy(beanMeta.getBeanClass(), Inject.class);
            for (Field field : fields) {
                DependencyMeta dependency = BeanDependencyResolver.getDependencyMeta(field);
                field.setAccessible(true);
                field.set(bean, findDependencyBean(dependency, beanContainer, beanMetaContainer));
            }
            beanContainer.addBean(beanMeta.getBeanName(), bean);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void handleMethodBasedBeanCreation(
            BeanContainer beanContainer,
            BeanMetaContainer beanMetaContainer,
            BeanMeta beanMeta
    ) {
        MethodBasedCreatorMeta creator1 = (MethodBasedCreatorMeta) beanMeta.getCreator();
        String creatorBeanName = creator1.getCreatorBeanName();
        Method method = creator1.getMethod();
        Parameter[] parameters = method.getParameters();
        Object[] parameterValues = new Object[parameters.length];
        for (int i = 0; i < parameters.length; i++) {
            Parameter parameter = parameters[i];
            DependencyMeta dependency = BeanDependencyResolver.getDependencyMeta(parameter);
            parameterValues[i] = findDependencyBean(dependency, beanContainer, beanMetaContainer);
        }
        try {
            Object bean = method.invoke(beanContainer.getBeanByName(creatorBeanName), parameterValues);
            beanContainer.addBean(beanMeta.getBeanName(), bean);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Object getExpressionValue(
            ExpressionBasedBeanDependencyMeta dependencyMeta,
            BeanMetaContainer beanMetaContainer,
            BeanContainer beanContainer) {
        Object result = null;
        String expression = dependencyMeta.getExpression();
        String[] expressionParts = BeanExpressionResolver.getExpressionParts(expression);
        String beanName = expressionParts[0];
        Object targetObject = beanContainer.getBeanByName(beanName);
        Class<?> targetType = beanMetaContainer.getByName(beanName).getBeanClass();

        for (int i = 1; i < expressionParts.length; i++) {
            try {
                Field declaredField = targetType.getDeclaredField(expressionParts[i]);
                declaredField.setAccessible(true);
                result = declaredField.get(targetObject);
                targetObject = result;
                targetType = result.getClass();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    public static Object findDependencyBean(
            DependencyMeta dependency,
            BeanContainer beanContainer,
            BeanMetaContainer beanMetaContainer
    ) {
        if (!(dependency.getType() instanceof DefaultDependencyTypes type)) {
            throw new RuntimeException("Not supported Dependency type");
        }
        switch (type) {
            case NAME_BASED -> {
                return beanContainer.getBeanByName(((NameBasedBeanDependencyMeta) dependency).getName());
            }
            case COLLECTION_BASED -> {
                return beanContainer.getBeansByType(((CollectionBasedBeanDependencyMeta) dependency).getAssignableType());
            }
            case MAP_BASED -> {
                return beanContainer.getBeansWithKeysByType(((MapBasedBeanDependencyMeta) dependency).getAssignableType());
            }
            case EXPRESSION_BASED -> {
                return getExpressionValue(
                        (ExpressionBasedBeanDependencyMeta) dependency,
                        beanMetaContainer,
                        beanContainer);
            }
        }
        return null;
    }

    public static void main(String[] args) throws ClassNotFoundException {
        ReadOnlyBeanContainer readOnlyBeanContainer = applicationContext("tr.com.cakar.endustrileri.turbo.context.beans");
        Set<ParentBean> beansByType = readOnlyBeanContainer.getBeansByType(ParentBean.class);
        for (Object bean : beansByType) {
            System.out.println("-------------------");
            ((ParentBean) bean).doAbstract();
        }

        CBean1 cBean1 = (CBean1) readOnlyBeanContainer.getBeanByName("cBean1");
        CBean2 cBean2 = (CBean2) readOnlyBeanContainer.getBeanByName("cBean2");
        System.out.println(cBean1.equals(cBean2.getcBean1()));
    }

}
