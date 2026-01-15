# Bean Meta

### Dependency


#### Dependency Types
- Property
- Bean
- Bean Collection


## Example
```java

public abstract class ParentBean { }

public interface ChildBean1 { }

public interface ChildBean2 { }

public class ChildBean1Impl extends ParentBean implements ChildBean1 { }

public class ChildBean2Impl extends ParentBean implements ChildBean2 { }

public class TestBean1 {
    
    private ChildBean1 childBean1;                          // OK
    private ChildBean2Impl childBean2Impl;                  // OK
    private Set<ParentBean> beansSet;                       // OK
    private Map<String,ParentBean> beansMappedByBeanKeys;   // OK
    private ParentBean childBean1;                          // OK
    
    private ParentBean parentBean;                          // NOT OK
    
}


```
