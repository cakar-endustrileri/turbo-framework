package tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.defults;


import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.annotations.Configuration;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults.ConstructorBasedCreatorMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults.MethodBasedCreatorMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults.NameBasedBeanDependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.common.AbstractAnnotationBasedPackageScannerBeanMetaReader;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.defaults.DefaultBeanTypes;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanConstructorResolver;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanDependencyResolver;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanNameResolver;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;
import tr.com.cakar.endustrileri.turbo.reflections.packages.PackageManager;

import java.util.HashSet;
import java.util.Set;

public class AtConfigurationMetadataReader extends AbstractAnnotationBasedPackageScannerBeanMetaReader<Configuration> {

    protected AtConfigurationMetadataReader(PackageManager packageManager) {
        super(packageManager);
    }

    public static AtConfigurationMetadataReader of(PackageManager packageManager) {
        return new AtConfigurationMetadataReader(packageManager);
    }

    @Override
    public Set<BeanMeta> readBeanMetas() {
        Set<BeanMeta> result = new HashSet<>();
        getAllTypesAnnotatedBy().forEach(configuration -> {
            BeanMeta configurationMeta = new BeanMeta();
            configurationMeta.setType(DefaultBeanTypes.CONFIGURATION_BASED);
            configurationMeta.setBeanClass(configuration);
            configurationMeta.setBeanName(BeanNameResolver.getBeanName(configuration));
            configurationMeta.setDependencies(BeanDependencyResolver.resolveDependency(configuration));
            configurationMeta.setCreator(ConstructorBasedCreatorMeta.of(BeanConstructorResolver.getCreatorConstructor(configuration)));

            result.add(configurationMeta);

            ClassManager.impl().getMethodsAnnotatedBy(configuration, Bean.class).forEach(creator -> {

                Class<?> returnType = creator.getReturnType();
                BeanMeta beanMeta = new BeanMeta();
                beanMeta.setType(DefaultBeanTypes.METHOD_BASED);
                beanMeta.setBeanClass(returnType);
                beanMeta.setBeanName(BeanNameResolver.getBeanNameOfMethod(creator));
                beanMeta.setDependencies(BeanDependencyResolver.resolveDependency(creator));
                beanMeta.setCreator(MethodBasedCreatorMeta.of(configurationMeta.getBeanName(), creator));
                // Here is the important part. Configuration bean is hidden dependency for methodBased beans.
                beanMeta.getDependencies().add(NameBasedBeanDependencyMeta.of(configurationMeta.getBeanName()));
                result.add(beanMeta);
            });
        });
        return result;
    }
}
