package tr.com.cakar.endustrileri.turbo.context.resolver;

import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;

import java.lang.reflect.Constructor;
import java.util.Collection;

public class BeanConstructorResolver {

    public static Constructor<?> getCreatorConstructor(Class<?> type){
        Collection<Constructor<?>> maybeCreatorConstructors = ClassManager.impl().getConstructorsAnnotatedBy(type, Inject.class);
        switch (maybeCreatorConstructors.size()){
            case 0:
                try {
                    return type.getConstructor();
                } catch (NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            case 1:
                return maybeCreatorConstructors.iterator().next();
            default:
                return null;
        }
    }
}
