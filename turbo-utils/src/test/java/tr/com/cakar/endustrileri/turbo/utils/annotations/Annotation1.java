package tr.com.cakar.endustrileri.turbo.utils.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.ANNOTATION_TYPE})
@Annotation3
public @interface Annotation1 {

    String differentProp();

    String prop3() default "";


    @Bind(annotation = Annotation3.class, attribute = "prop4")
    String prop4() default "";


}
