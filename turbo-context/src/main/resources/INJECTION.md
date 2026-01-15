# Dependency Injection

1. Singleton beans injections can control by bean key, or type
2. Collection bean injections can control by type
3. Bean fields can control by bean key with ```.``` notation.

### Singleton Bean As Field Injection Order
```
@Inject("testBean1")
private ParentBean maybeBean1;
```
1. value of @Inject
2. name of field
3. Default name of type

### Singleton Bean As Parameter Injection Order
```
public TestBean1 creatorFunction(
@Named("testBean1") ParentBean maybeBean1
) { . . . }
```
> [!WARNING] parameter names ignored by compiler!

1. value of @Named
2. Default name of type

### Collection Of Beans As Filed Injection Order
```
@Inject("setOfParentBeans")
private Set<ParentBean> maybeSetOfParentBeans;
```

> [!WARNING] no need any naming order for collections
1. Set of all beans which assignable by ```ParentBean```

### Collection Of Beans As Parameter Injection Order
```
public TestBean1 creatorFunction(
@Named("setOfParentBeans") Set<ParentBean> maybeSetOfParentBeans
) { . . . }
```
> [!WARNING] no need any naming order for collections
1. Set of all beans which assignable by ```ParentBean```

### Another Bean Field As Field Injection Order
```
@Bean("anotherTestBean1")
public class TestBean1 {
    private String x;
}

@Inject("anotherTestBean.x")
private String xOfAnotherTestBean;
```
1. value of @Inject


### Another Bean Field As Parameter Injection Order
```
@Bean("anotherTestBean1")
public class TestBean1 {
    private String x;
}

public TestBean1 creatorFunction(
@Named("anotherTestBean1.x") String x
) { . . . }
```
1. value of @Named