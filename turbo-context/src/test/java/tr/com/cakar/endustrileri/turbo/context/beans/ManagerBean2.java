package tr.com.cakar.endustrileri.turbo.context.beans;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;
import tr.com.cakar.endustrileri.turbo.context.annotations.Named;

import java.util.Map;

@Bean
public class ManagerBean2 {

    private final Map<String,ParentBean> allParentBeans;

    private final String subProperty1;

    @Inject
    public ManagerBean2(
            Map<String, ParentBean> allParentBeans,
            @Named("systemProperty.sub1.subProperty1") String subProperty1
    ) {
        this.allParentBeans = allParentBeans;
        this.subProperty1 = subProperty1;
    }
}
