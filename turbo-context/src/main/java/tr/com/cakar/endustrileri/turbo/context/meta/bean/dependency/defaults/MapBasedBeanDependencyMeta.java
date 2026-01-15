package tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyType;

public final class MapBasedBeanDependencyMeta extends TypeBasedBeanDependencyMeta {


    private MapBasedBeanDependencyMeta(Class<?> assignableType) {
        super(assignableType);
    }

    public static MapBasedBeanDependencyMeta of(Class<?> assignableType){
        return new MapBasedBeanDependencyMeta(assignableType);
    }

    @Override
    public DependencyType getType() {
        return DefaultDependencyTypes.MAP_BASED;
    }

}
