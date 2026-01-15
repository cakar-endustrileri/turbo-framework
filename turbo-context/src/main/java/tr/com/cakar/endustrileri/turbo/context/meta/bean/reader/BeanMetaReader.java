package tr.com.cakar.endustrileri.turbo.context.meta.bean.reader;



import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;

import java.util.Set;

public interface BeanMetaReader {
    Set<BeanMeta> readBeanMetas();
}
