package tr.com.cakar.endustrileri.turbo.utils.annotations;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface Bind {

    Class<? extends Annotation> annotation();

    String attribute();

}
