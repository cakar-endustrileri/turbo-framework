package tr.com.cakar.endustrileri.turbo.utils.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.TYPE, ElementType.METHOD})
@Annotation1(differentProp = "differentProp")
public @interface Annotation2 {

    String prop1();

    @Bind(annotation = Annotation1.class, attribute = "prop3")
    String prop3();

    @Bind(annotation = Annotation1.class, attribute = "prop4")
    String prop4();

    String prop2();
}
