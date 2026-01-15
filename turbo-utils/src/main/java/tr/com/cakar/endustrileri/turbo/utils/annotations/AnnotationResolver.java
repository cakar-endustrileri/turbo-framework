package tr.com.cakar.endustrileri.turbo.utils.annotations;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class AnnotationResolver {

    private final AnnotationResolverConfig config;


    public AnnotationResolver(AnnotationResolverConfig config) {
        this.config = config;
    }

    public static <A extends Annotation> void addToAnnotationMap(
            A annotation,
            Map<Class<? extends Annotation>, Map<String, Object>> annotationMap
    ) {
        try {
            resolveFor(annotation, null, annotationMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static <A extends Annotation> Map<Class<? extends Annotation>, Map<String, Object>> createAnnotationMap(A annotation) {
        Map<Class<? extends Annotation>, Map<String, Object>> annotationMap = new HashMap<>();
        addToAnnotationMap(annotation, annotationMap);
        return annotationMap;
    }

    public static <A extends Annotation> void resolveFor(
            A annotation,
            Map<String, Object> parameterMappedByBindAttributeName,
            Map<Class<? extends Annotation>, Map<String, Object>> annotationMap) throws Exception {
        Class<? extends Annotation> annotationType = annotation.annotationType();
        Method[] methods = annotationType.getDeclaredMethods();
        Map<Class<? extends Annotation>, Map<String, Object>> bindMapMappedByAnnotationType = new HashMap<>();
        for (Method annotationMethod : methods) {
            String key = annotationMethod.getName();
            Object value;
            if (parameterMappedByBindAttributeName != null && parameterMappedByBindAttributeName.containsKey(key)) {
                value = parameterMappedByBindAttributeName.get(key);
            } else {
                value = annotationMethod.invoke(annotation);
            }

            Bind maybeBind = annotationMethod.getAnnotation(Bind.class);
            if (maybeBind != null) {
                if (!bindMapMappedByAnnotationType.containsKey(maybeBind.annotation())) {
                    bindMapMappedByAnnotationType.put(maybeBind.annotation(), new HashMap<>());
                }
                bindMapMappedByAnnotationType.get(maybeBind.annotation()).put(key, value);
            }

            putAttribute(annotationMap, annotationType, key, value);
        }
        Annotation[] annotations = annotationType.getAnnotations();
        for (Annotation subAnnotation : annotations) {
            if (Retention.class.equals(subAnnotation.annotationType()) || Target.class.equals(subAnnotation.annotationType())) {
                continue;
            }
            resolveFor(subAnnotation, bindMapMappedByAnnotationType.get(subAnnotation.annotationType()), annotationMap);
        }
    }


    public static void putAttribute(
            Map<Class<? extends Annotation>, Map<String, Object>> annotationMap,
            Class<? extends Annotation> annotationType,
            String key,
            Object value
    ) {
        if (annotationMap.containsKey(annotationType)) {
            Map<String, Object> attributeMap = annotationMap.get(annotationType);
            if (attributeMap.containsKey(key)) {
                System.out.println("Already assigned : " + key + " " + value);
            } else {
                attributeMap.put(key, value);
            }

        } else {
            Map<String, Object> map = new HashMap<>();
            map.put(key, value);
            annotationMap.put(annotationType, map);
        }

    }
}
