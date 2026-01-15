package tr.com.cakar.endustrileri.turbo.context.bean.factory.impl;

import tr.com.cakar.endustrileri.turbo.context.container.bean.BeanContainer;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults.MethodBasedCreatorMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.BeanType;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.defaults.DefaultBeanTypes;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanDependencyResolver;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class MethodBasedBeanFactory extends AbstractBeanFactory {

    @Override
    public Object createBean(BeanMeta beanMeta, BeanContainer readOnlyBeanContainer) {
        MethodBasedCreatorMeta creator = (MethodBasedCreatorMeta) beanMeta.getCreator();
        String creatorBeanName = creator.getCreatorBeanName();
        Method method = creator.getMethod();
        Parameter[] parameters = method.getParameters();
        Object[] parameterValues = new Object[parameters.length];
        for (int i = 0; i < parameters.length; i++) {
            Parameter parameter = parameters[i];
            DependencyMeta dependency = BeanDependencyResolver.getDependencyMeta(parameter);
            parameterValues[i] = findDependentBean(dependency, readOnlyBeanContainer);
        }
        try {
            return method.invoke(readOnlyBeanContainer.getBeanByName(creatorBeanName), parameterValues);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Bean Creation Error : " + beanMeta.getBeanName());
        }
    }


    @Override
    public BeanType supportedType() {
        return DefaultBeanTypes.METHOD_BASED;
    }
}
