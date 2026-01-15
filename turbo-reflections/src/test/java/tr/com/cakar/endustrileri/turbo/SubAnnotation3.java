package tr.com.cakar.endustrileri.turbo;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.TYPE, ElementType.METHOD,ElementType.ANNOTATION_TYPE})
public @interface SubAnnotation3 {

    String subProp3() default "";
}
