package tr.com.cakar.endustrileri.turbo.context.beans;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;
import tr.com.cakar.endustrileri.turbo.context.annotations.Named;

@Bean
public class ChildBean1 extends ParentBean{

    private final BeanInterface2 impl1;
    private final BeanInterface2 impl2;

    @Inject
    public ChildBean1(
            CommonBean2 commonBean2,
            @Named("bean2Impl1") BeanInterface2 impl1,
            @Named("bean2Impl2") BeanInterface2 impl2) {
        super(commonBean2);
        this.impl1 = impl1;
        this.impl2 = impl2;
    }

    public void childBean1f(){
        System.out.println("childBean1 f");
        super.parentBeanMethod1();
        impl1.beanInterface2f();
        impl2.beanInterface2f();
    }

    @Override
    public void doAbstract() {
        System.out.println("childBean1 doAbstract");
        super.parentBeanMethod1();
        impl1.beanInterface2f();
        impl2.beanInterface2f();
    }
}
