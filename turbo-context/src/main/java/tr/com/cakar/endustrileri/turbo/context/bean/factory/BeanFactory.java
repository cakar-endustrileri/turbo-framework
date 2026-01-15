package tr.com.cakar.endustrileri.turbo.context.bean.factory;

import tr.com.cakar.endustrileri.turbo.context.container.bean.BeanContainer;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.BeanType;

public interface BeanFactory {

    Object createBean(BeanMeta beanMeta, BeanContainer readOnlyBeanContainer);

    BeanType supportedType();
}
