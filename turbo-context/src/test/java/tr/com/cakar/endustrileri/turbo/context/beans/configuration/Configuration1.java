package tr.com.cakar.endustrileri.turbo.context.beans.configuration;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.annotations.Configuration;
import tr.com.cakar.endustrileri.turbo.context.annotations.Named;
import tr.com.cakar.endustrileri.turbo.context.beans.BeanInterface2;
import tr.com.cakar.endustrileri.turbo.context.beans.CommonBean1;
import tr.com.cakar.endustrileri.turbo.context.beans.CommonBean3;
import tr.com.cakar.endustrileri.turbo.context.beans.property.PropertyBean1;

@Configuration
public class Configuration1 {

    @Bean("bean2Impl2")
    public BeanInterface2 impl2(
            @Named("differentCommonBean3") CommonBean3 x
    ) {
        return new BeanInterface2() {
            private CommonBean3 y = x;
            private CommonBean1 commonBean1 = commonBean1();

            @Override
            public void beanInterface2f() {
                System.out.println("bean2Impl2 f()");
                y.commonBean3f();
                commonBean1.commonBean1f();
            }
        };
    }


    @Bean
    public BeanInterface2 bean2Impl1(
            CommonBean3 differentCommonBean3
    ) {
        return new BeanInterface2() {
            private CommonBean3 x = differentCommonBean3;

            @Override
            public void beanInterface2f() {
                System.out.println("bean2Impl1 f()");
                x.commonBean3f();
            }
        };
    }

    @Bean
    public CommonBean1 commonBean1() {
        return new CommonBean1();
    }

    @Bean("systemProperty")
    public PropertyBean1 propertyBean1() {
        return PropertyBean1.of("p1", "sp1", "sp2");
    }
}
