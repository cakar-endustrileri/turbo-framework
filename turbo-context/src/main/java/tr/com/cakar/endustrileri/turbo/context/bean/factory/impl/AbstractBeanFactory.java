package tr.com.cakar.endustrileri.turbo.context.bean.factory.impl;

import tr.com.cakar.endustrileri.turbo.context.bean.factory.BeanFactory;
import tr.com.cakar.endustrileri.turbo.context.container.bean.ReadOnlyBeanContainer;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.defaults.*;

public abstract class AbstractBeanFactory implements BeanFactory {

    protected Object findDependentBean(
            DependencyMeta dependency,
            ReadOnlyBeanContainer beanContainer
    ) {
        if (!(dependency.getType() instanceof DefaultDependencyTypes type)) {
            throw new RuntimeException("Not supported Dependency type");
        }
        switch (type) {
            case NAME_BASED -> {
                return beanContainer.getBeanByName(((NameBasedBeanDependencyMeta) dependency).getName());
            }
            case COLLECTION_BASED -> {
                return beanContainer.getBeansByType(((CollectionBasedBeanDependencyMeta) dependency).getAssignableType());
            }
            case MAP_BASED -> {
                return beanContainer.getBeansWithKeysByType(((MapBasedBeanDependencyMeta) dependency).getAssignableType());
            }
            case EXPRESSION_BASED -> {
                return beanContainer.getBeanValueByExpression(((ExpressionBasedBeanDependencyMeta) dependency).getExpression());
            }
        }
        return null;
    }
}
