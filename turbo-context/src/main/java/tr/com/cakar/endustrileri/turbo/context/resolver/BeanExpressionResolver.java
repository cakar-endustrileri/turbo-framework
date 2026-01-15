package tr.com.cakar.endustrileri.turbo.context.resolver;

import tr.com.cakar.endustrileri.turbo.utils.ObjectUtils;

public class BeanExpressionResolver {

    private static final String EXPRESSION_SPLITTER = ".";
    private static final String EXPRESSION_REGEX_SPLITTER = "\\.";

    public static boolean isExpression(String maybeExpression) {
        return ObjectUtils.isNotEmpty(maybeExpression) && maybeExpression.contains(EXPRESSION_SPLITTER);
    }

    public static String[] getExpressionParts(String maybeExpression){
        if(isExpression(maybeExpression)){
            return maybeExpression.split(EXPRESSION_REGEX_SPLITTER);
        }
        return new String[]{""};
    }

    public static String getTargetBeanOfExpression(String maybeExpression) {
        return getExpressionParts(maybeExpression)[0];
    }
}
