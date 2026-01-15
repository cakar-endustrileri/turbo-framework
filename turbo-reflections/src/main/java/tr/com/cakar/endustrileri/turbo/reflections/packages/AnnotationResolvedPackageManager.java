package tr.com.cakar.endustrileri.turbo.reflections.packages;

import tr.com.cakar.endustrileri.turbo.reflections.packages.actions.ClassResourceFilter;
import tr.com.cakar.endustrileri.turbo.utils.annotations.AnnotationMeta;
import tr.com.cakar.endustrileri.turbo.utils.annotations.AnnotationResolver;

import java.lang.annotation.Annotation;
import java.util.*;
import java.util.stream.Collectors;

class AnnotationResolvedPackageManager extends SimplePackageManagerImpl {

        private Map<Class<?>, Set<AnnotationMeta>> annotationMetaSetMappedByClass;

    AnnotationResolvedPackageManager(String... packages) throws ClassNotFoundException {
        super(packages);
        this.annotationMetaSetMappedByClass = new HashMap<>();
        super.filter(ClassResourceFilter.IS_CLASS)
                .forEach(it -> {
                    Set<AnnotationMeta> annotationMetaSet = new HashSet<>();
                    Annotation[] annotations = it.getAnnotations();
                    for(Annotation annotation : annotations){
                        annotationMetaSet.add(new AnnotationMeta(annotation));
                    }
                    annotationMetaSetMappedByClass.put(it,annotationMetaSet);
                });
    }

    @Override
    public Collection<Class<?>> getAllClassesAnnotatedBy(Class<? extends Annotation> annotation) {
        return this.annotationMetaSetMappedByClass
                .entrySet()
                .stream()
                .filter(it -> it.getValue().stream().anyMatch(that -> that.isAnnotatedBy(annotation)))
                .map(it -> it.getKey())
                .collect(Collectors.toList());
    }
}
