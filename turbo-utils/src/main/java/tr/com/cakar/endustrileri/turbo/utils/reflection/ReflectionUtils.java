package tr.com.cakar.endustrileri.turbo.utils.reflection;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Set;

public class ReflectionUtils {

    private static final ReflectionUtilsImpl IMPL = new ReflectionUtilsImpl();

    public static boolean isAnnotatedBy(AnnotatedElement element, Class<? extends Annotation> annotation) {
        return IMPL.isAnnotatedBy(element, annotation);
    }

    public static <T extends Annotation> T getAnnotation(AnnotatedElement element, Class<T> annotation) {
        return IMPL.getAnnotation(element, annotation);
    }

    public static Collection<Method> getMethodsAnnotatedBy(Class<?> clazz, Class<? extends Annotation> annotation) {
        return IMPL.getMethodsAnnotatedBy(clazz, annotation);
    }

    public static Collection<Field> getFieldsAnnotatedBy(Class<?> clazz, Class<? extends Annotation> annotation) {
        return IMPL.getFieldsAnnotatedBy(clazz, annotation);
    }

    public static Set<Class<?>> getAssignableTypes(Class<?> clazz) {
        return IMPL.getAssignableTypes(clazz);
    }

    public static Collection<Constructor<?>> getConstructorsAnnotatedBy(Class<?> clazz, Class<? extends Annotation> annotation) {
        return IMPL.getConstructorsAnnotatedBy(clazz, annotation);
    }

    public static Collection<Method> getAllDeclaredMethods(Class<?> clazz){
        return IMPL.getAllDeclaredMethods(clazz);
    }
}
