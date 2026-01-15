package tr.com.cakar.endustrileri.turbo.builder;

import tr.com.cakar.endustrileri.turbo.compiler.FastCompiler;
import tr.com.cakar.endustrileri.turbo.dynamicproxy.ProxyAction;
import tr.com.cakar.endustrileri.turbo.template.ProxyAsInstanceTemplate;
import tr.com.cakar.endustrileri.turbo.util.ProxyGeneratorUtils;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DynamicProxyBuilder<T> {

    private BuilderContext<T> context;

    public static <T> DynamicProxyBuilder<T> withClass(Class<T> type,Object... dependencies){
        DynamicProxyBuilder<T> builder = new DynamicProxyBuilder<>();
        builder.context = new BuilderContext<>();
        builder.context.type = type;
        builder.context.dependencies = dependencies;
        builder.context.proxyActionsMappedByMethodSignatures = new HashMap<>();
        return builder;
    }

    public DynamicProxyBuilder<T> withMethod(Method method, ProxyAction proxyAction){
        this.context.bind(ProxyGeneratorUtils.generateMethodKey(method),proxyAction);
        return this;
    }

    public MethodSelectorBuilder<T> withMethod(
            Class<?> returnType,
            String methodName,
            Class<?>[] methodParameterTypes){
        return new MethodSelectorBuilder<T>(this,ProxyGeneratorUtils.generateMethodKey(returnType,methodName,methodParameterTypes));
    }

    public MethodSelectorBuilder<T> withMethod(
            Method method){
        return new MethodSelectorBuilder<T>(this,ProxyGeneratorUtils.generateMethodKey(method));
    }

    public T build() throws Exception{
        Class<?>[] dependencyTypes = new Class<?>[this.context.dependencies.length];
        for(int i = 0 ; i < this.context.dependencies.length ; i++){
            dependencyTypes[i] = this.context.dependencies[i].getClass();
        }
        ProxyAsInstanceTemplate proxyAsInstanceTemplate = new ProxyAsInstanceTemplate(this.context.type,dependencyTypes);

        Class<?> proxyClass = new FastCompiler().compileClass(proxyAsInstanceTemplate.toTemplate());

        Object[] constructorArguments = new Object[this.context.dependencies.length + 1];

        for(int i = 0 ; i < this.context.dependencies.length ; i++){
            constructorArguments[i] = this.context.dependencies[i];
        }
        constructorArguments[constructorArguments.length - 1] = this.context.proxyActionsMappedByMethodSignatures;

        return (T) proxyClass.getConstructors()[0].newInstance(constructorArguments);
    }

    public static class MethodSelectorBuilder<T> {
        private final DynamicProxyBuilder<T> parent;
        private final String methodKey;

        private MethodSelectorBuilder(DynamicProxyBuilder<T> parent, String methodKey) {
            this.parent = parent;
            this.methodKey = methodKey;
        }

        public DynamicProxyBuilder<T> bind(ProxyAction proxyAction){
            parent.context.bind(methodKey,proxyAction);
            return parent;
        }
    }

    public static class BuilderContext<T> {
        private Class<T> type;
        private Object[] dependencies;
        private Map<String, List<ProxyAction>> proxyActionsMappedByMethodSignatures = new HashMap<>();

        public void bind(String methodKey,ProxyAction proxyAction){
            if(!proxyActionsMappedByMethodSignatures.containsKey(methodKey)){
                proxyActionsMappedByMethodSignatures.put(methodKey,new ArrayList<>());
            }
            proxyActionsMappedByMethodSignatures.get(methodKey).add(proxyAction);
        }
    }
}
