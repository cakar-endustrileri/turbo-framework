package tr.com.cakar.endustrileri.turbo.template;

import tr.com.cakar.endustrileri.turbo.template.info.ConstructorInfo;
import tr.com.cakar.endustrileri.turbo.utils.string.QuickStringBuilder;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

public class ProxyAsInstanceTemplate extends AbstractProxyTemplate {

    protected final String dependencyArray;

    private final Class<?>[] dependencyTypes;

    public ProxyAsInstanceTemplate(
            Class<?> sourceClass,
            Class<?>... dependencyTypes) {
        super(sourceClass, "Proxy", "tr.com.cakar.endustrileri.turbo.proxy");
        this.dependencyTypes = dependencyTypes;
        QuickStringBuilder builder = new QuickStringBuilder();
        if (dependencyTypes.length > 0) {
            for (int i = 0; i < dependencyTypes.length; i++) {
                builder.line("(", dependencyTypes[i].getSimpleName(), ") dependencies[", i, "],");
                addImports(dependencyTypes[i]);
            }
            builder.removeLastChars(1);
        }
        dependencyArray = builder.toString();
    }

    public ProxyAsInstanceTemplate(
            Class<?> sourceClass,
            Constructor<?> targetConstructor
    ) {
        this(sourceClass,targetConstructor.getParameterTypes());
    }


    @Override
    protected List<String> variables() {
        return new ArrayList<>();
    }

    @Override
    protected ConstructorInfo constructor() {
        List<String> dependencyStr = new ArrayList<>();
        List<String> dependencyPassStr = new ArrayList<>();

            for (int i = 0; i < dependencyTypes.length; i++) {
                String parameterName = "arg" + i;
                dependencyStr.add(dependencyTypes[i].getSimpleName() + " " + parameterName);
                dependencyPassStr.add(parameterName);
                addImports(dependencyTypes[i]);
            }

        return new ConstructorInfo(
                dependencyStr,
                dependencyPassStr,
                ""
        );
    }

    @Override
    protected String methodCallStr() {
        return proxyClassName + ".super";
    }

}
