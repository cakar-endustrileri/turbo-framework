package tr.com.cakar.endustrileri.turbo.context.bean.factory.impl;

import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;
import tr.com.cakar.endustrileri.turbo.context.container.bean.BeanContainer;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults.ConstructorBasedCreatorMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.BeanType;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.defaults.DefaultBeanTypes;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanDependencyResolver;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Parameter;
import java.util.Collection;

public class ClassBasedBeanFactory extends AbstractBeanFactory {

    @Override
    public Object createBean(BeanMeta beanMeta, BeanContainer readOnlyBeanContainer) {
        Constructor<?> constructor = ((ConstructorBasedCreatorMeta) beanMeta.getCreator()).getConstructor();
        Parameter[] parameters = constructor.getParameters();
        Object[] parameterValues = new Object[parameters.length];
        for (int i = 0; i < parameters.length; i++) {
            Parameter parameter = parameters[i];
            DependencyMeta dependency = BeanDependencyResolver.getDependencyMeta(parameter);
            parameterValues[i] = findDependentBean(dependency, readOnlyBeanContainer);
        }
        try {
            Object bean = constructor.newInstance(parameterValues);
            Collection<Field> fields = ClassManager.impl().getFieldsAnnotatedBy(beanMeta.getBeanClass(), Inject.class);
            for (Field field : fields) {
                DependencyMeta dependency = BeanDependencyResolver.getDependencyMeta(field);
                field.setAccessible(true);
                field.set(bean, findDependentBean(dependency, readOnlyBeanContainer));
            }
            return bean;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Bean Creation Error : " + beanMeta.getBeanName());
        }
    }


    @Override
    public BeanType supportedType() {
        return DefaultBeanTypes.CLASS_BASED;
    }
}
