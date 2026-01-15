package tr.com.cakar.endustrileri.turbo.context.container.bean;

public interface BeanContainer extends ReadOnlyBeanContainer {

    void addBean(String beanName,Object bean);

}
