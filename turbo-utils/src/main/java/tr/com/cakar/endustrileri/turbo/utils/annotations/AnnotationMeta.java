package tr.com.cakar.endustrileri.turbo.utils.annotations;

import java.lang.annotation.Annotation;
import java.util.Map;

public final class AnnotationMeta {

    private final Map<Class<? extends Annotation>, Map<String, Object>> annotationMap;

    public <A extends Annotation> AnnotationMeta(A targetAnnotation) {
        this.annotationMap = AnnotationResolver.createAnnotationMap(targetAnnotation);
    }

    public <A extends Annotation> boolean isAnnotatedBy(Class<A> annotationType) {
        return annotationMap.containsKey(annotationType);
    }

    public <A extends Annotation> Map<String, Object> getValueMapOf(Class<A> annotationType) {
        return annotationMap.get(annotationType);
    }

    public <A extends Annotation> Object getValueOf(Class<A> annotationType, String key) {
        return annotationMap.containsKey(annotationType)
                ? annotationMap.get(annotationType).get(key)
                : null;
    }
}
