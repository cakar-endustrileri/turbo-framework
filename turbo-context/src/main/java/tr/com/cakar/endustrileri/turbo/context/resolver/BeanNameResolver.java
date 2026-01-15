package tr.com.cakar.endustrileri.turbo.context.resolver;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;
import tr.com.cakar.endustrileri.turbo.context.annotations.Named;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;
import tr.com.cakar.endustrileri.turbo.utils.ObjectUtils;
import tr.com.cakar.endustrileri.turbo.utils.annotations.AnnotationMeta;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class BeanNameResolver {

    public static String defaultBeanName(Class<?> type) {
        String simpleName = type.getSimpleName();
        char c[] = simpleName.toCharArray();
        c[0] = Character.toLowerCase(c[0]);
        return new String(c);
    }

    public static String getBeanName(Class<?> type) {
        if(ClassManager.impl().isAnnotatedBy(type,Bean.class)){
            Bean atBean = ClassManager.impl().getAnnotation(type, Bean.class);
            AnnotationMeta atBeanMeta = new AnnotationMeta(atBean);
            String maybeValue = atBeanMeta.getValueOf(Bean.class, "value").toString();
            if(maybeValue != null && !maybeValue.isEmpty()){
                return maybeValue;
            }
            String maybeName = atBeanMeta.getValueOf(Bean.class, "name").toString();
            if(maybeName != null && !maybeName.isEmpty()){
                return maybeName;
            }
        }else{
            Annotation[] annotations = type.getAnnotations();
            System.out.println(annotations);
        }
        return defaultBeanName(type);
    }

    /*
    public static String getBeanName(Class<?> type) {
        if(ClassManager.impl().isAnnotatedBy(type,Bean.class)){
            Bean atBean = ClassManager.impl().getAnnotation(type, Bean.class);
            if(!atBean.value().isEmpty()){
                return atBean.value();
            }
            if(!atBean.name().isEmpty()){
                return atBean.name();
            }
        }
        return defaultBeanName(type);
    }*/

    public static String getBeanNameOfMethod(Method creator) {
        if(ClassManager.impl().isAnnotatedBy(creator,Bean.class)){
            Bean atBean = ClassManager.impl().getAnnotation(creator, Bean.class);
            if(!atBean.value().isEmpty()){
                return atBean.value();
            }
            if(!atBean.name().isEmpty()){
                return atBean.name();
            }
        }
        return creator.getName();
    }

    public static String getOrDefaultBeanName(Method creatorMethod, String maybeBeanName) {
        if (ObjectUtils.isNotEmpty(maybeBeanName) && !maybeBeanName.isEmpty()) {
            return maybeBeanName;
        } else {
            return creatorMethod.getName();
        }
    }

    public static String getBeanNameOfParameter(Parameter parameter) {
        Class<?> parameterType = parameter.getType();
        if (ClassManager.impl().isAnnotatedBy(parameter, Named.class)) {
            Named atNamed = ClassManager.impl().getAnnotation(parameter, Named.class);
            return atNamed.value();
        } else {
            return defaultBeanName(parameterType);
        }
    }

    public static String getBeanNameOfField(Field dependencyField) {
        Class<?> dependencyType = dependencyField.getType();
        Inject atInject = ClassManager.impl().getAnnotation(dependencyField, Inject.class);
        if(!atInject.name().isEmpty()){
            return atInject.name();
        }
        if(!atInject.value().isEmpty()){
            return atInject.value();
        }
        return defaultBeanName(dependencyType);
    }



}
