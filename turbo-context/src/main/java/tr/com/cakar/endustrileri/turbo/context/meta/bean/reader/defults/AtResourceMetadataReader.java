package tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.defults;

import tr.com.cakar.endustrileri.turbo.context.meta.bean.BeanMeta;
import tr.com.cakar.endustrileri.turbo.context.meta.bean.reader.common.AbstractPackageScanBeanMetaReader;
import tr.com.cakar.endustrileri.turbo.reflections.packages.PackageManager;

import java.util.HashSet;
import java.util.Set;

public class AtResourceMetadataReader extends AbstractPackageScanBeanMetaReader {

    protected AtResourceMetadataReader(PackageManager packageManager) {
        super(packageManager);
    }

    public static AtResourceMetadataReader of(PackageManager packageManager){
        return new AtResourceMetadataReader(packageManager);
    }

    @Override
    public Set<BeanMeta> readBeanMetas() {
        return new HashSet<>();
    }
}
