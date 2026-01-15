package tr.com.cakar.endustrileri.turbo.context.container.bean.impl;

import tr.com.cakar.endustrileri.turbo.context.container.bean.BeanContainer;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanExpressionResolver;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanNameResolver;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class DefaultBeanContainerImpl implements BeanContainer {

    private final Map<String, Object> beansMappedByNames;
    private final Map<String, Set<String>> beanNamesSetsMappedByTypeKeys;

    public DefaultBeanContainerImpl() {
        this.beansMappedByNames = new HashMap<>();
        this.beanNamesSetsMappedByTypeKeys = new HashMap<>();
    }


    @Override
    public void addBean(String beanName, Object bean) {
        if (!beansMappedByNames.containsKey(beanName)) {
            beansMappedByNames.put(beanName, bean);
            Class<?> type = bean.getClass();
            Set<Class<?>> assignableTypes = ClassManager.impl().getAssignableTypes(type);
            for (Class<?> assignableType : assignableTypes) {
                if (!assignableType.isAnonymousClass()) {
                    String typeKey = BeanNameResolver.defaultBeanName(assignableType);
                    beanNamesSetsMappedByTypeKeys.putIfAbsent(typeKey, new HashSet<>());
                    beanNamesSetsMappedByTypeKeys.get(typeKey).add(beanName);
                }
            }
        }
    }

    @Override
    public Object getBeanByName(String beanName) {
        if (beansMappedByNames.containsKey(beanName)) {
            return beansMappedByNames.get(beanName);
        }
        if (beanNamesSetsMappedByTypeKeys.containsKey(beanName)) {
            Set<String> aliases = beanNamesSetsMappedByTypeKeys.get(beanName);
            if (aliases.size() == 1) {
                return getBeanByName(aliases.iterator().next());
            }
        }
        return null;
    }

    @Override
    public <T> Set<T> getBeansByType(Class<T> type) {
        return beanNamesSetsMappedByTypeKeys.get(BeanNameResolver.defaultBeanName(type))
                .stream()
                .map(it -> (T) beansMappedByNames.get(it))
                .collect(Collectors.toSet());
    }

    @Override
    public <T> Map<String, T> getBeansWithKeysByType(Class<T> type) {
        return beanNamesSetsMappedByTypeKeys.get(BeanNameResolver.defaultBeanName(type))
                .stream()
                .collect(Collectors.toMap(it -> it, it -> (T) beansMappedByNames.get(it)));
    }

    @Override
    public Object getBeanValueByExpression(String expression){
        Object result = null;
        String[] expressionParts = BeanExpressionResolver.getExpressionParts(expression);
        String beanName = expressionParts[0];
        Object targetObject = getBeanByName(beanName);
        Class<?> targetType = targetObject.getClass();
        for (int i = 1; i < expressionParts.length; i++) {
            try {
                Field declaredField = targetType.getDeclaredField(expressionParts[i]);
                declaredField.setAccessible(true);
                result = declaredField.get(targetObject);
                targetObject = result;
                targetType = result.getClass();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    @Override
    public boolean isBeanExist(String beanName) {
        return beansMappedByNames.containsKey(beanName);
    }

}
