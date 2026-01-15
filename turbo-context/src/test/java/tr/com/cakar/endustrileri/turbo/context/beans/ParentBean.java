package tr.com.cakar.endustrileri.turbo.context.beans;

import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;

public abstract class ParentBean {

    @Inject
    private CommonBean1 commonBean1;
    private final CommonBean2 commonBean2;

    public ParentBean(CommonBean2 commonBean2) {
        this.commonBean2 = commonBean2;
    }

    public void parentBeanMethod1(){
        System.out.println("parentBean Method1");
        commonBean1.commonBean1f();
        commonBean2.commonBean2f();
    }

    public abstract void doAbstract();
}
