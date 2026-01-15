package tr.com.cakar.endustrileri.turbo.util;

import tr.com.cakar.endustrileri.turbo.utils.string.QuickStringBuilder;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class ProxyGeneratorUtils {

    public static String generateMethodKey(
            Method method
    ) {
        return methodKey(method.getReturnType().getSimpleName(), method.getName(), methodKeyParameterTypes(method.getParameters()));
    }

    public static String generateMethodKey(
            Class<?> returnType,
            String methodName,
            Parameter[] methodParameters
    ) {
        return methodKey(returnType.getSimpleName(),methodName,methodKeyParameterTypes(methodParameters));
    }

    public static String generateMethodKey(
            Class<?> returnType,
            String methodName,
            Class<?>... methodParameterTypes
    ) {
       return methodKey(returnType.getSimpleName(),methodName,methodKeyParameterTypes(methodParameterTypes));
    }

    public static String generateMethodKey(
            String returnTypeStr,
            String methodName,
            String... methodParametersStr
    ) {
        return methodKey(returnTypeStr,methodName,methodKeyParameterTypes(methodParametersStr));
    }

    private static String methodKey(
            String returnPart,
            String namePart,
            String parametersPart
    ) {
        return returnPart + "-" + namePart + "[" + parametersPart + "]";
    }

    private static String methodKeyParameterTypes(Parameter[] methodParameters) {
        QuickStringBuilder methodKeyParameterTypes = new QuickStringBuilder();
        if (methodParameters.length > 0) {
            for (Parameter parameter : methodParameters) {
                methodKeyParameterTypes.line(parameter.getType().getSimpleName(), ",");
            }
            methodKeyParameterTypes.removeLastChars(1);
        }
        return methodKeyParameterTypes.toString();
    }

    private static String methodKeyParameterTypes(Class<?>[] methodParameterTypes) {
        QuickStringBuilder methodKeyParameterTypes = new QuickStringBuilder();
        if (methodParameterTypes.length > 0) {
            for (Class<?> parameter : methodParameterTypes) {
                methodKeyParameterTypes.line(parameter.getSimpleName(), ",");
            }
            methodKeyParameterTypes.removeLastChars(1);
        }
        return methodKeyParameterTypes.toString();
    }

    private static String methodKeyParameterTypes(String[] methodParametersStr) {
        QuickStringBuilder methodKeyParameterTypes = new QuickStringBuilder();
        if (methodParametersStr.length > 0) {
            for (String parameterStr : methodParametersStr) {
                methodKeyParameterTypes.line(parameterStr, ",");
            }
            methodKeyParameterTypes.removeLastChars(1);
        }
        return methodKeyParameterTypes.toString();
    }
}
