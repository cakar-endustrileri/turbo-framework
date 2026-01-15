package tr.com.cakar.endustrileri.turbo.util;

import tr.com.cakar.endustrileri.turbo.utils.string.QuickStringBuilder;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class ProxyMethodUtils {

    public static String toMethodSignature(Method method, boolean override) {
        return new QuickStringBuilder()
                .ifNewLine(override,1,"@Override")
                .tab(1).line(Modifier.toString(method.getModifiers()), " ", method.getReturnType().getSimpleName(), " ",method.getName(), "(")
                .mapAndAssociateWordsBy(method.getParameters(), ",",(parameter) -> parameter.getType().getSimpleName() + " " + parameter.getName())
                .newLine(") {")
                .toString();
    }

    public static String toMethodCall(Method method){
        return new QuickStringBuilder()
                .line(method.getName(),"(")
                .mapAndAssociateWordsBy(method.getParameters(),",", parameter -> parameter.getName())
                .line(")")
                .toString();
    }


}
