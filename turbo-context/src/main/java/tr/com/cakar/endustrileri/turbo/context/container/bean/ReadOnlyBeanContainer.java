package tr.com.cakar.endustrileri.turbo.context.container.bean;

import java.util.Map;
import java.util.Set;

public interface ReadOnlyBeanContainer {

    Object getBeanByName(String beanName);

    <T> Set<T> getBeansByType(Class<T> type);

    <T> Map<String,T> getBeansWithKeysByType(Class<T> type);

    Object getBeanValueByExpression(String expression);

    boolean isBeanExist(String beanName);
}
