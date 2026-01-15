package tr.com.cakar.endustrileri.turbo.template.info;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ConstructorTemplate {
    private final List<VariableInfo> proxyVariables;
    private final List<VariableInfo> superVariables;

    private Set<Class<?>> postConstructUsedTypes;

    private String postConstructBody;

    public ConstructorTemplate(){
        this.proxyVariables = new ArrayList<>();
        this.superVariables = new ArrayList<>();
    }

    public void addProxyVariable(Class<?> type,String name){
        this.proxyVariables.add(VariableInfo.of(type,name));
    }

    public void addSuperVariable(Class<?> type,String name){
        this.superVariables.add(VariableInfo.of(type,name));
    }

    public List<VariableInfo> getProxyVariables() {
        return proxyVariables;
    }

    public List<VariableInfo> getSuperVariables() {
        return superVariables;
    }

    public Set<Class<?>> getPostConstructUsedTypes() {
        return postConstructUsedTypes;
    }

    public void setPostConstructUsedTypes(Set<Class<?>> postConstructUsedTypes) {
        this.postConstructUsedTypes = postConstructUsedTypes;
    }

    public String getPostConstructBody() {
        return postConstructBody;
    }

    public void setPostConstructBody(String postConstructBody) {
        this.postConstructBody = postConstructBody;
    }
}
