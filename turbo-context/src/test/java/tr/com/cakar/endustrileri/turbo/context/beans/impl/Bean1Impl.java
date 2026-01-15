package tr.com.cakar.endustrileri.turbo.context.beans.impl;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.beans.BeanInterface1;

@Bean
public class Bean1Impl implements BeanInterface1 {
    @Override
    public void beanInterface1f() {
        System.out.println("bean1Impl1 f");
    }
}
