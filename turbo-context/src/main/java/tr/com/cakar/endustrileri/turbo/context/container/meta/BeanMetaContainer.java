package tr.com.cakar.endustrileri.turbo.context.container.meta;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;

import java.util.Collection;

public interface BeanMetaContainer {

    void addMeta(BeanMeta beanMeta);

    void addAllMeta(Collection<BeanMeta> beanMetas);

    Collection<BeanMeta> getAll();

    BeanMeta getByName(String name);

    Collection<BeanMeta> getByType(Class<?> type);
}
