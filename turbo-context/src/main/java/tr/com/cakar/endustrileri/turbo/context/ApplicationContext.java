package tr.com.cakar.endustrileri.turbo.context;

import tr.com.cakar.endustrileri.turbo.context.container.bean.ReadOnlyBeanContainer;

public interface ApplicationContext {

    ReadOnlyBeanContainer start();

}
