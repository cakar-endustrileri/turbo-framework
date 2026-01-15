package tr.com.cakar.endustrileri.turbo.context.beans;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;

@Bean
public class ChildBean2 extends ParentBean{

    private final BeanInterface1 beanInterface1;

    @Inject
    public ChildBean2(
            BeanInterface1 beanInterface1,
            CommonBean2 commonBean2) {
        super(commonBean2);
        this.beanInterface1 = beanInterface1;
    }

    public void childBean1f(){
        System.out.println("childBean1 f");
        super.parentBeanMethod1();
        beanInterface1.beanInterface1f();
    }

    @Override
    public void doAbstract() {
        System.out.println("childBean2 doAbstract");
        super.parentBeanMethod1();
        beanInterface1.beanInterface1f();
    }
}
