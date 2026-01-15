package tr.com.cakar.endustrileri.turbo.reflections.packages.actions;

public interface ClassResourceFilter {
    ClassResourceFilter IS_CLASS = (source) -> !source.isAnnotation() && !source.isInterface() && !source.isEnum();
    ClassResourceFilter IS_INTERFACE = (source) -> source.isInterface();
    ClassResourceFilter IS_ANNOTATION = (source) -> source.isAnnotation();
    ClassResourceFilter IS_ENUM = (source) -> source.isEnum();
    boolean isAcceptable(Class<?> source);
}
