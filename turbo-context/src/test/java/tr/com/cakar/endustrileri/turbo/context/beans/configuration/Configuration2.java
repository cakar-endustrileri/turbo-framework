package tr.com.cakar.endustrileri.turbo.context.beans.configuration;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.annotations.Configuration;
import tr.com.cakar.endustrileri.turbo.context.annotations.Named;

@Configuration
public class Configuration2 {


    @Bean
    public CBean2 cBean2(
            @Named("systemProperty.sub1.subProperty1") String subProperty1
    ){
        return new CBean2(cBean1(subProperty1));
    }

    @Bean
    public CBean1 cBean1(
            @Named("systemProperty.sub1.subProperty1") String subProperty1
    ){
        return new CBean1(subProperty1);
    }
}
