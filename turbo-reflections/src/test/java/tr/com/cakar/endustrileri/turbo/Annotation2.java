package tr.com.cakar.endustrileri.turbo;

import tr.com.cakar.endustrileri.turbo.utils.annotations.Bind;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.TYPE, ElementType.METHOD,ElementType.ANNOTATION_TYPE})
@SubAnnotation1
@SubAnnotation3
public @interface Annotation2 {

    String prop2();

    @Bind(annotation = SubAnnotation3.class, attribute = "subProp3")
    String subProp3();

    @Bind(annotation = SubAnnotation1.class, attribute = "subProp1")
    String subProp1();
}
