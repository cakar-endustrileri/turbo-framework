package tr.com.cakar.endustrileri.turbo.reflections.classes;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.Collection;
import java.util.Set;

public interface ClassManager {

    static ClassManager impl() {
        return ClassManagerImpl.INSTANCE;
    }

    boolean isAnnotatedBy(AnnotatedElement element,Class<? extends Annotation> annotation);

    <T extends Annotation> T getAnnotation(AnnotatedElement element, Class<T> annotation);

    Collection<Method> getMethodsAnnotatedBy(Class<?> clazz, Class<? extends Annotation> annotation);

    Collection<Field> getFieldsAnnotatedBy(Class<?> cls, Class<? extends Annotation> annotation);

    Set<Class<?>> getAssignableTypes(Class<?> clazz);

    Collection<Constructor<?>> getConstructorsAnnotatedBy(Class<?> clazz, Class<? extends Annotation> annotation);

    Collection<Method> getAllDeclaredMethods(Class<?> clazz);

}
