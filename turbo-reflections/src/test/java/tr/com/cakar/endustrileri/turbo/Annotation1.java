package tr.com.cakar.endustrileri.turbo;

import tr.com.cakar.endustrileri.turbo.utils.annotations.Bind;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.TYPE, ElementType.METHOD,ElementType.ANNOTATION_TYPE})
@SubAnnotation1
@SubAnnotation2
public @interface Annotation1 {

    String prop1();

    @Bind(annotation = SubAnnotation1.class, attribute = "subProp1")
    String subProp1();

    @Bind(annotation = SubAnnotation2.class, attribute = "subProp2")
    String subProp2();

}
