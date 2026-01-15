package tr.com.cakar.endustrileri.turbo.reflections.packages;

import tr.com.cakar.endustrileri.turbo.reflections.packages.actions.ClassResourceFilter;
import tr.com.cakar.endustrileri.turbo.reflections.packages.scanner.PackageScanner;
import tr.com.cakar.endustrileri.turbo.utils.ObjectUtils;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;


class SimplePackageManagerImpl implements PackageManager {

    protected final Collection<Class<?>> classes;

    SimplePackageManagerImpl(String... packages) throws ClassNotFoundException {
        this.classes = PackageScanner.scanPackages(packages);
    }

    protected Stream<Class<?>> filter(ClassResourceFilter classResourceFilter){
        return classes.stream()
                .filter(it -> classResourceFilter.isAcceptable(it));
    }

    // Class Methods

    @Override
    public Collection<Class<?>> getAllClasses() {
        return filter(ClassResourceFilter.IS_CLASS)
                .collect(Collectors.toSet());
    }

    @Override
    public Collection<Class<?>> getAllClassesAnnotatedBy(Class<? extends Annotation> annotation) {
        return filter(ClassResourceFilter.IS_CLASS)
                .filter(cls -> ObjectUtils.isNotEmpty(cls.getAnnotation(annotation)))
                .collect(Collectors.toSet());
    }

    @Override
    public <T> Collection<Class<? extends T>> getAllClassExtendedBy(Class<T> subType) {
        return filter(ClassResourceFilter.IS_CLASS)
                .filter(cls -> subType.isAssignableFrom(cls))
                .map(cls -> (Class<T>) cls)
                .collect(Collectors.toSet());
    }

    @Override
    public <T> Collection<Class<? extends T>> getAllClassesImplementedBy(Class<T> subType) {
        return filter(ClassResourceFilter.IS_CLASS)
                .filter(cls -> subType.isAssignableFrom(cls))
                .map(cls -> (Class<T>) cls)
                .collect(Collectors.toSet());
    }

    // Interface Methods

    @Override
    public Collection<Class<?>> getAllInterfaces() {
        return filter(ClassResourceFilter.IS_INTERFACE)
                .collect(Collectors.toSet());
    }

    // Enum Methods

    @Override
    public Collection<Class<?>> getAllEnums() {
        return filter(ClassResourceFilter.IS_ENUM)
                .collect(Collectors.toSet());
    }

    // Annotation Methods

    @Override
    public Collection<Class<?>> getAllAnnotations() {
        return filter(ClassResourceFilter.IS_ANNOTATION)
                .collect(Collectors.toSet());
    }





}
