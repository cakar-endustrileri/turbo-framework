package tr.com.cakar.endustrileri.turbo.context.bean.proxy;

import tr.com.cakar.endustrileri.turbo.compiler.FastCompiler;

public class BeanProxyCompiler {

    private final static BeanProxyCompiler INSTANCE = new BeanProxyCompiler();

    private final FastCompiler fastCompiler;

    private BeanProxyCompiler(){
        this.fastCompiler = new FastCompiler();
    }

    public static Class<?> compileProxy(String source) throws ClassNotFoundException{
        return INSTANCE.fastCompiler.compileClass(source);
    }
}
