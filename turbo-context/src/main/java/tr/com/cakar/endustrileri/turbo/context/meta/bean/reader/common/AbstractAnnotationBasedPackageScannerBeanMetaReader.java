package tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.common;

import tr.com.cakar.endustrileri.turbo.reflections.packages.PackageManager;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.util.Collection;

public abstract class AbstractAnnotationBasedPackageScannerBeanMetaReader<T extends Annotation>
        extends AbstractPackageScanBeanMetaReader {

    private final Class<T> supportedAnnotationType;

    protected AbstractAnnotationBasedPackageScannerBeanMetaReader(PackageManager packageManager) {
        super(packageManager);
        this.supportedAnnotationType = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
    }


    protected Collection<Class<?>> getAllTypesAnnotatedBy(){
        return getPackageManager().getAllClassesAnnotatedBy(supportedAnnotationType);
    }
}
