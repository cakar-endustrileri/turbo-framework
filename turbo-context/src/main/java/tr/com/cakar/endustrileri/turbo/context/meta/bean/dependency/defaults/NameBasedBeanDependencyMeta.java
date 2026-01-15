package tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyType;

public final class NameBasedBeanDependencyMeta implements DependencyMeta {
    private final String name;

    private NameBasedBeanDependencyMeta(String name) {
        this.name = name;
    }

    public static NameBasedBeanDependencyMeta of(String name){
        return new NameBasedBeanDependencyMeta(name);
    }

    @Override
    public DependencyType getType() {
        return DefaultDependencyTypes.NAME_BASED;
    }

    public String getName() {
        return name;
    }
}
