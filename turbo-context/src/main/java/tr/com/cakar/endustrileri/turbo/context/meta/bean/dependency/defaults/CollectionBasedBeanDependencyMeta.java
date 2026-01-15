package tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyType;

public final class CollectionBasedBeanDependencyMeta extends TypeBasedBeanDependencyMeta {

    private CollectionBasedBeanDependencyMeta(Class<?> assignableType) {
        super(assignableType);
    }

    public static CollectionBasedBeanDependencyMeta of(Class<?> assignableType){
        return new CollectionBasedBeanDependencyMeta(assignableType);
    }

    @Override
    public DependencyType getType() {
        return DefaultDependencyTypes.COLLECTION_BASED;
    }

}
