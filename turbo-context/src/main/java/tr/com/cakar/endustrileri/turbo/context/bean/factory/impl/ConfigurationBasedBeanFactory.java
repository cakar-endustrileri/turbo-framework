package tr.com.cakar.endustrileri.turbo.context.bean.factory.impl;

import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;
import tr.com.cakar.endustrileri.turbo.context.bean.proxy.BeanProxyCompiler;
import tr.com.cakar.endustrileri.turbo.context.container.bean.BeanContainer;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults.ConstructorBasedCreatorMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.BeanType;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.defaults.DefaultBeanTypes;
import tr.com.cakar.endustrileri.turbo.context.bean.proxy.ConfigurationProxyTemplate;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanDependencyResolver;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Parameter;
import java.util.Collection;

public class ConfigurationBasedBeanFactory extends AbstractBeanFactory {


    @Override
    public Object createBean(BeanMeta beanMeta, BeanContainer beanContainer) {
        Constructor<?> constructor = ((ConstructorBasedCreatorMeta) beanMeta.getCreator()).getConstructor();
        Parameter[] parameters = constructor.getParameters();
        Object[] parameterValues = new Object[parameters.length];
        for (int i = 0; i < parameters.length; i++) {
            Parameter parameter = parameters[i];
            DependencyMeta dependency = BeanDependencyResolver.getDependencyMeta(parameter);
            parameterValues[i] = findDependentBean(dependency, beanContainer);
        }
        try {
            Object bean = createProxy(beanMeta.getBeanClass(), constructor, parameterValues, beanContainer);
            Collection<Field> fields = ClassManager.impl().getFieldsAnnotatedBy(beanMeta.getBeanClass(), Inject.class);
            for (Field field : fields) {
                DependencyMeta dependency = BeanDependencyResolver.getDependencyMeta(field);
                field.setAccessible(true);
                field.set(bean, findDependentBean(dependency, beanContainer));
            }
            return bean;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Bean Creation Error : " + beanMeta.getBeanName());
        }
    }

    private Object createProxy(
            Class<?> configurationType,
            Constructor<?> constructor,
            Object[] parameterValues,
            BeanContainer beanContainer) throws Exception {
        String proxyClassStr = ConfigurationProxyTemplate.of(configurationType, constructor).toTemplate();
        Class<?> proxyClass = BeanProxyCompiler.compileProxy(proxyClassStr);
        Object[] newParameterValues = new Object[parameterValues.length + 1];
        newParameterValues[0] = beanContainer;
        for (int i = 1; i < newParameterValues.length; i++) {
            newParameterValues[i] = parameterValues[i - 1];
        }
        return proxyClass.getConstructors()[0].newInstance(newParameterValues);
    }

    @Override
    public BeanType supportedType() {
        return DefaultBeanTypes.CONFIGURATION_BASED;
    }

}
