package tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.defults;


import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults.ConstructorBasedCreatorMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.common.AbstractAnnotationBasedPackageScannerBeanMetaReader;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.defaults.DefaultBeanTypes;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanConstructorResolver;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanNameResolver;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanDependencyResolver;
import tr.com.cakar.endustrileri.turbo.reflections.packages.PackageManager;

import java.util.Set;
import java.util.stream.Collectors;

public class AtBeanMetadataReader extends AbstractAnnotationBasedPackageScannerBeanMetaReader<Bean> {

    protected AtBeanMetadataReader(PackageManager packageManager) {
        super(packageManager);
    }

    public static AtBeanMetadataReader of(PackageManager packageManager){
        return new AtBeanMetadataReader(packageManager);
    }

    @Override
    public Set<BeanMeta> readBeanMetas() {
        return getAllTypesAnnotatedBy().stream()
                .map(it -> {
                    BeanMeta beanMeta = new BeanMeta();
                    beanMeta.setType(DefaultBeanTypes.CLASS_BASED);
                    beanMeta.setBeanClass(it);
                    beanMeta.setBeanName(BeanNameResolver.getBeanName(it));
                    beanMeta.setDependencies(BeanDependencyResolver.resolveDependency(it));
                    beanMeta.setCreator(ConstructorBasedCreatorMeta.of(BeanConstructorResolver.getCreatorConstructor(it)));
                    return beanMeta;
                })
                .collect(Collectors.toSet());
    }
}
