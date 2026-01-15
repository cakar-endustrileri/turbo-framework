package tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyType;

public final class ExpressionBasedBeanDependencyMeta implements DependencyMeta {
    private final String expression;

    private ExpressionBasedBeanDependencyMeta(String expression) {
        this.expression = expression;
    }

    public static ExpressionBasedBeanDependencyMeta of(String expression){
        return new ExpressionBasedBeanDependencyMeta(expression);
    }

    @Override
    public DependencyType getType() {
        return DefaultDependencyTypes.EXPRESSION_BASED;
    }

    public String getExpression() {
        return expression;
    }
}
