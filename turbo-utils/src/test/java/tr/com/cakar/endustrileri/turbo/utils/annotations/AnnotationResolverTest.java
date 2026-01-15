package tr.com.cakar.endustrileri.turbo.utils.annotations;

@Annotation2(prop1 = "prop1", prop2 = "prop2", prop3 = "prop3", prop4 = "prop4")
public class AnnotationResolverTest {

    public static void main(String[] args) {
        AnnotationMeta annotationMeta = new AnnotationMeta(AnnotationResolverTest.class.getAnnotation(Annotation2.class));
        System.out.println(annotationMeta.isAnnotatedBy(Annotation1.class));
    }
}
