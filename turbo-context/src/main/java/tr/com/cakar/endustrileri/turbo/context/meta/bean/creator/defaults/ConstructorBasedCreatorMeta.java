package tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.CreatorMeta;

import java.lang.reflect.Constructor;

public class ConstructorBasedCreatorMeta implements CreatorMeta {
    private final Constructor<?> constructor;

    private ConstructorBasedCreatorMeta(Constructor<?> constructor) {
        this.constructor = constructor;
    }

    public static ConstructorBasedCreatorMeta of(Constructor<?> constructor){
        return new ConstructorBasedCreatorMeta(constructor);
    }

    public Constructor<?> getConstructor() {
        return constructor;
    }
}
