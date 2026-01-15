package tr.com.cakar.endustrileri.turbo.reflections.packages;

import java.lang.annotation.Annotation;
import java.util.Collection;

public interface PackageManager {

    static PackageManager of(String... packages) throws ClassNotFoundException {
        return new AnnotationResolvedPackageManager(packages);
    }


    Collection<Class<?>> getAllClasses();

    Collection<Class<?>> getAllClassesAnnotatedBy(Class<? extends Annotation> annotation);

    <T> Collection<Class<? extends T>> getAllClassExtendedBy(Class<T> subType);

    <T> Collection<Class<? extends T>> getAllClassesImplementedBy(Class<T> subType);

    Collection<Class<?>> getAllInterfaces();

    Collection<Class<?>> getAllEnums();

    Collection<Class<?>> getAllAnnotations();
}
