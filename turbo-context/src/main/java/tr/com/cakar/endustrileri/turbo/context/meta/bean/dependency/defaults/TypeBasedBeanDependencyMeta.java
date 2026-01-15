package tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;

public abstract class TypeBasedBeanDependencyMeta implements DependencyMeta {

    private final Class<?> assignableType;

    protected TypeBasedBeanDependencyMeta(Class<?> assignableType) {
        this.assignableType = assignableType;
    }

    public Class<?> getAssignableType() {
        return assignableType;
    }
}
