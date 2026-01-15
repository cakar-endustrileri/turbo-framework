package tr.com.cakar.endustrileri.turbo.context;

import tr.com.cakar.endustrileri.turbo.context.beans.ManagerBean2;
import tr.com.cakar.endustrileri.turbo.context.beans.configuration.CBean1;
import tr.com.cakar.endustrileri.turbo.context.container.bean.ReadOnlyBeanContainer;
import tr.com.cakar.endustrileri.turbo.context.impl.DefaultApplicationContextImpl;

import java.util.Set;

public class TestApplicationContext {

    public static void main(String[] args) throws Exception{
        ApplicationContext applicationContext = new DefaultApplicationContextImpl(new String[]{"tr.com.cakar.endustrileri.turbo.context.beans"}, Set.of());
        ReadOnlyBeanContainer start = applicationContext.start();

        Object managerBean2 = start.getBeanByName("managerBean2");
        Set<ManagerBean2> beansByType = start.getBeansByType(ManagerBean2.class);
        System.out.println(managerBean2.equals(beansByType.iterator().next()));

        Set<CBean1> beansByType1 = start.getBeansByType(CBean1.class);
        System.out.println(beansByType1.iterator().next().getSub());
    }
}
