package tr.com.cakar.endustrileri.turbo.template.info;

import tr.com.cakar.endustrileri.turbo.util.ProxyGeneratorUtils;
import tr.com.cakar.endustrileri.turbo.utils.string.QuickStringBuilder;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class MethodInfo {

    private final Method method;
    private final Class<?> returnType;
    private final String returnTypeSimpleName;
    private final Parameter[] methodParameters;
    private final String methodName;
    private final String methodKey;

    public MethodInfo(Method method){
        this.method = method;
        this.returnType = method.getReturnType();
        this.methodParameters = method.getParameters();
        this.methodName = method.getName();
        this.returnTypeSimpleName = returnType.getSimpleName();
        this.methodKey = ProxyGeneratorUtils.generateMethodKey(method);
    }

    public boolean hasReturnType(){
        return !void.class.equals(returnType);
    }

    public boolean hasParameters(){
        return this.methodParameters.length > 0 ;
    }

    public Method getMethod() {
        return method;
    }

    public Class<?> getReturnType() {
        return returnType;
    }

    public String getReturnTypeSimpleName() {
        return returnTypeSimpleName;
    }

    public Parameter[] getMethodParameters() {
        return methodParameters;
    }

    public String getMethodName() {
        return methodName;
    }

    public String getMethodKey() {
        return methodKey;
    }
}
