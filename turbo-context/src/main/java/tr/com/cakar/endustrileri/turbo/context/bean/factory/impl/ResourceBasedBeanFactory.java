package tr.com.cakar.endustrileri.turbo.context.bean.factory.impl;

import tr.com.cakar.endustrileri.turbo.context.container.bean.BeanContainer;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.BeanType;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.defaults.DefaultBeanTypes;

public class ResourceBasedBeanFactory extends AbstractBeanFactory {

    @Override
    public Object createBean(BeanMeta beanMeta, BeanContainer readOnlyBeanContainer) {
        return null;
    }


    @Override
    public BeanType supportedType() {
        return DefaultBeanTypes.RESOURCE_BASED;
    }
}
