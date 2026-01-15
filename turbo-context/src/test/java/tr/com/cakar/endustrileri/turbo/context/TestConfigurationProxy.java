package tr.com.cakar.endustrileri.turbo.context;

import tr.com.cakar.endustrileri.turbo.context.beans.ParentBean;
import tr.com.cakar.endustrileri.turbo.context.beans.configuration.CBean1;
import tr.com.cakar.endustrileri.turbo.context.beans.configuration.CBean2;
import tr.com.cakar.endustrileri.turbo.context.container.bean.ReadOnlyBeanContainer;
import tr.com.cakar.endustrileri.turbo.context.impl.DefaultApplicationContextImpl;

import java.util.Set;

public class TestConfigurationProxy {

    public static void main(String[] args) throws Exception{
        ApplicationContext applicationContext = new DefaultApplicationContextImpl(new String[]{"tr.com.cakar.endustrileri.turbo.context.beans"}, Set.of());
        ReadOnlyBeanContainer readOnlyBeanContainer = applicationContext.start();

        Set<ParentBean> beansByType = readOnlyBeanContainer.getBeansByType(ParentBean.class);
        for (Object bean : beansByType) {
            System.out.println("-------------------");
            ((ParentBean) bean).doAbstract();
        }

        CBean1 cBean1 = (CBean1) readOnlyBeanContainer.getBeanByName("cBean1");
        CBean2 cBean2 = (CBean2) readOnlyBeanContainer.getBeanByName("cBean2");
        System.out.println(cBean1.equals(cBean2.getcBean1()));
    }
}
