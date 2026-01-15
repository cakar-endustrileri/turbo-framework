package tr.com.cakar.endustrileri.turbo.context.meta.clazz.loader;

import tr.com.cakar.endustrileri.turbo.context.meta.clazz.ClassMeta;

import java.util.Collection;

public interface ClassMetaLoader {

    Collection<ClassMeta> loadClassMeta();
}
