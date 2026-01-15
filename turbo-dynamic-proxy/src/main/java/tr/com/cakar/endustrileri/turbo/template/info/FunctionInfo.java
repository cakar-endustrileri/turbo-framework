package tr.com.cakar.endustrileri.turbo.template.info;

import java.util.Set;

public class FunctionInfo {
    private final String functionStr;
    private final Set<Class<?>> usedTypes;

    public FunctionInfo(String functionStr, Set<Class<?>> usedTypes) {
        this.functionStr = functionStr;
        this.usedTypes = usedTypes;
    }

    public String getFunctionStr() {
        return functionStr;
    }

    public Set<Class<?>> getUsedTypes() {
        return usedTypes;
    }
}
