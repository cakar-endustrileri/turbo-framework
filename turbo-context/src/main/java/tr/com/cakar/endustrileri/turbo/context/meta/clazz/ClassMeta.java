package tr.com.cakar.endustrileri.turbo.context.meta.clazz;

import java.lang.annotation.Annotation;
import java.util.Map;

public class ClassMeta {

    private final Class<?> targetClass;
    private final Map<Class<? extends Annotation>, Map<String, Object>> annotationMap;


    public ClassMeta(
            Class<?> targetClass,
            Map<Class<? extends Annotation>, Map<String, Object>> annotationMap) {
        this.targetClass = targetClass;
        this.annotationMap = annotationMap;
    }
}
