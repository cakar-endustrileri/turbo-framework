package tr.com.cakar.endustrileri.turbo.context.resolver;

import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults.*;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class BeanDependencyResolver {

    public static Set<DependencyMeta> resolveDependency(Class<?> type) {
        Set<DependencyMeta> result = new HashSet<>();
        Collection<Field> dependencyFields = ClassManager.impl().getFieldsAnnotatedBy(type, Inject.class);
        for (Field dependencyField : dependencyFields) {
            result.add(getDependencyMeta(dependencyField));
        }

        Parameter[] dependencyParameters = BeanConstructorResolver.getCreatorConstructor(type).getParameters();
        for (Parameter dependencyParameter : dependencyParameters) {
            result.add(getDependencyMeta(dependencyParameter));
        }
        return result;
    }

    public static Set<DependencyMeta> resolveDependency(Method creatorMethod) {
        Set<DependencyMeta> result = new HashSet<>();
        Parameter[] methodParameters = creatorMethod.getParameters();
        for (Parameter dependencyParameter : methodParameters) {
            result.add(getDependencyMeta(dependencyParameter));
        }
        return result;
    }

    public static DependencyMeta getDependencyMeta(Field field) {
        Class<?> type = field.getType();
        if (isCollection(type)) {
            return CollectionBasedBeanDependencyMeta.of(getHiddenType(field, 0));
            //return TypeBasedBeanDependencyMeta.of(getHiddenType(field, 0));
        }
        if (isMap(type)) {
            return MapBasedBeanDependencyMeta.of(getHiddenType(field, 1));
            //return TypeBasedBeanDependencyMeta.of(getHiddenType(field, 1));
        }
        String beanNameOfField = BeanNameResolver.getBeanNameOfField(field);
        if (BeanExpressionResolver.isExpression(beanNameOfField)) {
            return ExpressionBasedBeanDependencyMeta.of(beanNameOfField);
        }
        return NameBasedBeanDependencyMeta.of(beanNameOfField);
    }

    public static DependencyMeta getDependencyMeta(Parameter parameter) {
        Class<?> type = parameter.getType();
        if (isCollection(type)) {
            return CollectionBasedBeanDependencyMeta.of(getHiddenType(parameter, 0));
        }
        if (isMap(type)) {
            return MapBasedBeanDependencyMeta.of(getHiddenType(parameter, 1));
        }
        String beanNameOfField = BeanNameResolver.getBeanNameOfParameter(parameter);
        if (BeanExpressionResolver.isExpression(beanNameOfField)) {
            return ExpressionBasedBeanDependencyMeta.of(beanNameOfField);
        }
        return NameBasedBeanDependencyMeta.of(beanNameOfField);
    }

    private static boolean isMap(Class<?> type) {
        return Map.class.isAssignableFrom(type);
    }

    private static boolean isCollection(Class<?> type) {
        return Collection.class.isAssignableFrom(type);
    }


    private static Class<?> getHiddenType(Field field, int index) {
        ParameterizedType parameterizedType = ((ParameterizedType) field.getAnnotatedType().getType());
        return (Class<?>) parameterizedType.getActualTypeArguments()[index];
    }

    private static Class<?> getHiddenType(Parameter parameter, int index) {
        ParameterizedType parameterizedType = ((ParameterizedType) parameter.getParameterizedType());
        return (Class<?>) parameterizedType.getActualTypeArguments()[index];
    }
}
