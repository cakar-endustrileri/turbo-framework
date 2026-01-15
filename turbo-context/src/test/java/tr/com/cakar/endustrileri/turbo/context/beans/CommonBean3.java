package tr.com.cakar.endustrileri.turbo.context.beans;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;

@Bean("differentCommonBean3")
public class CommonBean3 {

    public void commonBean3f(){
        System.out.println("commonBean3 f");
    }
}
