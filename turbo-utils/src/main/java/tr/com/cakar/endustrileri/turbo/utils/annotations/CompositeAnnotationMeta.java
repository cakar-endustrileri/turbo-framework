package tr.com.cakar.endustrileri.turbo.utils.annotations;

import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Map;

public class CompositeAnnotationMeta {

    private final Map<Class<? extends Annotation>, Map<String, Object>> annotationMap;

    public CompositeAnnotationMeta(Class<?> type) {
        this.annotationMap = new HashMap<>();
        Annotation[] annotations = type.getAnnotations();
        for(Annotation annotation : annotations) {
            AnnotationResolver.addToAnnotationMap(annotation,annotationMap);
        }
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
