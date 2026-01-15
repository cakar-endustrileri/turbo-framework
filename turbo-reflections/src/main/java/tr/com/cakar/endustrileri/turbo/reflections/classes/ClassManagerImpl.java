package tr.com.cakar.endustrileri.turbo.reflections.classes;

import tr.com.cakar.endustrileri.turbo.utils.ObjectUtils;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.*;
import java.util.stream.Collectors;

final class ClassManagerImpl implements ClassManager {
    final static ClassManagerImpl INSTANCE = new ClassManagerImpl();

    @Override
    public boolean isAnnotatedBy(AnnotatedElement element, Class<? extends Annotation> annotation) {
        return ObjectUtils.isNotEmpty(element)
                ? ObjectUtils.isNotEmpty(annotation)
                ? ObjectUtils.isNotEmpty(element.getAnnotation(annotation))
                : false
                : false;
    }

    @Override
    public <T extends Annotation> T getAnnotation(AnnotatedElement element, Class<T> annotation) {
        return element.getAnnotation(annotation);
    }


    @Override
    public Collection<Method> getMethodsAnnotatedBy(Class<?> cls, Class<? extends Annotation> annotation) {
        return ObjectUtils.isNotEmpty(cls)
                ? ObjectUtils.isNotEmpty(annotation)
                ? Arrays.stream(cls.getDeclaredMethods())
                .filter(method -> ObjectUtils.isNotEmpty(method.getAnnotation(annotation)))
                .collect(Collectors.toList())
                : Collections.emptyList()
                : Collections.emptyList();
    }

    @Override
    public Collection<Field> getFieldsAnnotatedBy(Class<?> cls, Class<? extends Annotation> annotation) {
        if (ObjectUtils.isEmpty(cls) || ObjectUtils.isEmpty(annotation)) {
            return Collections.emptyList();
        }
        Set<Field> allFields = new HashSet<>();
        Class<?> pointer = cls;
        do {
            Field[] declaredFieldsOfPointer = pointer.getDeclaredFields();
            for (Field maybeAnnotatedField : declaredFieldsOfPointer) {
                if (maybeAnnotatedField.isAnnotationPresent(annotation)) {
                    allFields.add(maybeAnnotatedField);
                }
            }
            pointer = pointer.getSuperclass();
        } while (ObjectUtils.isNotEmpty(pointer) && !Object.class.equals(pointer));
        return allFields;
    }

    @Override
    public Set<Class<?>> getAssignableTypes(Class<?> clazz) {
        Set<Class<?>> result = new HashSet<>();
        do {
            result.add(clazz);
            Class<?>[] interfaces = clazz.getInterfaces();
            result.addAll(Arrays.asList(interfaces));
            clazz = clazz.getSuperclass();
        } while (ObjectUtils.isNotEmpty(clazz) && !Object.class.equals(clazz));
        return result;
    }

    @Override
    public Collection<Constructor<?>> getConstructorsAnnotatedBy(Class<?> clazz, Class<? extends Annotation> annotation) {
        Constructor<?>[] constructors = clazz.getConstructors();
        Set<Constructor<?>> result = new HashSet<>();
        for (Constructor<?> constructor : constructors) {
            if (ObjectUtils.isNotEmpty(constructor.getAnnotation(annotation))) {
                result.add(constructor);
            }
        }
        return result;
    }

    @Override
    public Collection<Method> getAllDeclaredMethods(Class<?> clazz) {
        Class<?> current = clazz;
        Set<Method> result = new HashSet<>();
        do {
            result.addAll(Arrays.asList(current.getDeclaredMethods()));
            current = current.getSuperclass();
        } while (ObjectUtils.isNotEmpty(current) && !Object.class.equals(current));
        return result;
    }
}
