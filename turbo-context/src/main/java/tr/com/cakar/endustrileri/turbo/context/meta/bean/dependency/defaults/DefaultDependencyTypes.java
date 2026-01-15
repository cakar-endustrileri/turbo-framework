package tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyType;

public enum DefaultDependencyTypes implements DependencyType {
    TYPE_BASED,
    COLLECTION_BASED,
    MAP_BASED,
    NAME_BASED,
    EXPRESSION_BASED
    ;
}
