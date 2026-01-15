package tr.com.cakar.endustrileri.turbo.context.meta.clazz.loader.defaults;

import tr.com.cakar.endustrileri.turbo.context.meta.clazz.ClassMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.clazz.loader.ClassMetaLoader;
import tr.com.cakar.endustrileri.turbo.reflections.packages.PackageManager;
import tr.com.cakar.endustrileri.turbo.utils.annotations.AnnotationResolver;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

public class PackageBasedClassMetaLoader implements ClassMetaLoader {

    private final PackageManager packageManager;

    public static PackageBasedClassMetaLoader of(PackageManager packageManager) {
        return new PackageBasedClassMetaLoader(packageManager);
    }

    private PackageBasedClassMetaLoader(PackageManager packageManager) {
        this.packageManager = packageManager;
    }

    @Override
    public Collection<ClassMeta> loadClassMeta() {
        return packageManager.getAllClasses().stream()
                .map(it -> {
                    return new ClassMeta(it,null);

                }).collect(Collectors.toList());
    }

}
