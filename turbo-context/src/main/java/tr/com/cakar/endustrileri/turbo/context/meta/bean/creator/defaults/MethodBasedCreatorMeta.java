package tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.defaults;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.CreatorMeta;

import java.lang.reflect.Method;

public class MethodBasedCreatorMeta implements CreatorMeta {

    private final String creatorBeanName;
    private final Method method;

    private MethodBasedCreatorMeta(String creatorBeanName, Method method) {
        this.creatorBeanName = creatorBeanName;
        this.method = method;
    }

    public static MethodBasedCreatorMeta of(String creatorBeanName,Method method){
        return new MethodBasedCreatorMeta(creatorBeanName, method);
    }

    public Method getMethod() {
        return method;
    }

    public String getCreatorBeanName() {
        return creatorBeanName;
    }
}
