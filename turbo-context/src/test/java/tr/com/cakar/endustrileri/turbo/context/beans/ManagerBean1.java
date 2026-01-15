package tr.com.cakar.endustrileri.turbo.context.beans;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.annotations.Inject;
import tr.com.cakar.endustrileri.turbo.context.beans.property.SubProperty1;

import java.util.Set;

@Bean
public class ManagerBean1 {

    @Inject
    private Set<ParentBean> parentBeans;

    @Inject("systemProperty.sub1.subProperty1")
    private String subSystemProp1;

    @Inject("systemProperty.sub1")
    private SubProperty1 subProperty1;

    @Inject("customAnnotatedBeanWithDifferentKey")
    private CustomAnnotatedBean customAnnotatedBean;
}
