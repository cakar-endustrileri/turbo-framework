package tr.com.cakar.endustrileri.turbo.context.beans.annotations;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.utils.annotations.Bind;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@Bean
public @interface CustomBean {


    @Bind(annotation = Bean.class , attribute = "name")
    String name() default "";

    @Bind(annotation = Bean.class , attribute = "value")
    String value() default "";

    String customAttribute() default "";
}
