package tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.common;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.BeanMetaReader;
import tr.com.cakar.endustrileri.turbo.reflections.packages.PackageManager;

public abstract class AbstractPackageScanBeanMetaReader implements BeanMetaReader {
    private final PackageManager packageManager;
    protected AbstractPackageScanBeanMetaReader(PackageManager packageManager) {
        this.packageManager = packageManager;
    }

    protected PackageManager getPackageManager(){
        return this.packageManager;
    }
}
