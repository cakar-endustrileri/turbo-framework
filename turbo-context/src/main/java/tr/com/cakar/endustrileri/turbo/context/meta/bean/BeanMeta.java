package tr.com.cakar.endustrileri.turbo.context.meta.bean;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.creator.CreatorMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.dependency.DependencyMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.type.BeanType;

import java.util.Set;

public class BeanMeta {

    private BeanType type;
    private String beanName;
    private Class<?> beanClass;
    private Set<DependencyMeta> dependencies;
    private CreatorMeta creator;

    public BeanType getType() {
        return type;
    }

    public void setType(BeanType type) {
        this.type = type;
    }

    public String getBeanName() {
        return beanName;
    }

    public void setBeanName(String beanName) {
        this.beanName = beanName;
    }

    public Class<?> getBeanClass() {
        return beanClass;
    }

    public void setBeanClass(Class<?> beanClass) {
        this.beanClass = beanClass;
    }

    public Set<DependencyMeta> getDependencies() {
        return dependencies;
    }

    public void setDependencies(Set<DependencyMeta> dependencies) {
        this.dependencies = dependencies;
    }

    public CreatorMeta getCreator() {
        return creator;
    }

    public void setCreator(CreatorMeta creator) {
        this.creator = creator;
    }
}
