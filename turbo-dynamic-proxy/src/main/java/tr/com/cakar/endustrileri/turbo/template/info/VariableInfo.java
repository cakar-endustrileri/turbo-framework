package tr.com.cakar.endustrileri.turbo.template.info;

public class VariableInfo {
    private final Class<?> type;
    private final String name;

    public static VariableInfo of(Class<?> type,String name){
        return new VariableInfo(type,name);
    }

    private VariableInfo(Class<?> type, String name) {
        this.type = type;
        this.name = name;
    }

    public Class<?> getType() {
        return type;
    }

    public String getName() {
        return name;
    }
}
