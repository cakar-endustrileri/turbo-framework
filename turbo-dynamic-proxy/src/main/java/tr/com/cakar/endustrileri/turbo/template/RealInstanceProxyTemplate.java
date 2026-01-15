package tr.com.cakar.endustrileri.turbo.template;

import tr.com.cakar.endustrileri.turbo.template.info.ConstructorInfo;

import java.util.List;

public class RealInstanceProxyTemplate extends AbstractProxyTemplate{

    protected RealInstanceProxyTemplate(Class<?> sourceClass) {
        super(sourceClass, "Proxy", "tr.com.cakar.endustirleri.turbo.proxy");
    }

    @Override
    protected List<String> variables() {
        return List.of("private final " + sourceClassName + " realInstance");
    }

    @Override
    protected ConstructorInfo constructor() {
        return new ConstructorInfo(
                List.of(sourceClassName + " realInstance"),
                List.of("null","null"),
                "this.realInstance = realInstance;"
        );
    }

    @Override
    protected String methodCallStr() {
        return "this.realInstance";
    }

}
