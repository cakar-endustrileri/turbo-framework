package tr.com.cakar.endustrileri.turbo.context.container.meta.impl;

import tr.com.cakar.endustrileri.turbo.context.container.meta.BeanMetaContainer;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanNameResolver;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;

import java.util.*;
import java.util.stream.Collectors;

public class DefaultBeanMetaContainerImpl implements BeanMetaContainer {

    private final Map<String, BeanMeta> beanMetasMappedByNames;
    private final Map<String, Set<String>> beanMetaNamesSetsMappedByTypeKeys;

    public DefaultBeanMetaContainerImpl() {
        this.beanMetasMappedByNames = new HashMap<>();
        this.beanMetaNamesSetsMappedByTypeKeys = new HashMap<>();
    }

    @Override
    public void addMeta(BeanMeta beanMeta) {
        if (!beanMetasMappedByNames.containsKey(beanMeta.getBeanName())) {
            beanMetasMappedByNames.put(beanMeta.getBeanName(), beanMeta);
            Set<Class<?>> assignableTypes = ClassManager.impl().getAssignableTypes(beanMeta.getBeanClass());
            for (Class<?> assignableType : assignableTypes) {
                String typeKey = BeanNameResolver.defaultBeanName(assignableType);
                beanMetaNamesSetsMappedByTypeKeys.putIfAbsent(typeKey, new HashSet<>());
                beanMetaNamesSetsMappedByTypeKeys.get(typeKey).add(beanMeta.getBeanName());
            }
        }
    }

    @Override
    public void addAllMeta(Collection<BeanMeta> beanMetas) {
        beanMetas.forEach(it -> addMeta(it));
    }

    @Override
    public Collection<BeanMeta> getAll() {
        return beanMetasMappedByNames.values();
    }

    @Override
    public BeanMeta getByName(String name) {
        if(beanMetasMappedByNames.containsKey(name)){
            return beanMetasMappedByNames.get(name);
        }
        Set<String> strings = beanMetaNamesSetsMappedByTypeKeys.get(name);
        if (strings.size() == 1) {
            return beanMetasMappedByNames.get(strings.iterator().next());
        } else {
            System.out.println("bean not found: " + name);
        }
        return null;
    }

    @Override
    public Collection<BeanMeta> getByType(Class<?> type) {
        return beanMetaNamesSetsMappedByTypeKeys.get(BeanNameResolver.defaultBeanName(type))
                .stream()
                .map(it -> getByName(it))
                .collect(Collectors.toSet());
    }


}
