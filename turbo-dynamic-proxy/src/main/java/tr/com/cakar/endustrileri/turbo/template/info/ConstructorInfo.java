package tr.com.cakar.endustrileri.turbo.template.info;

import java.util.List;

public class ConstructorInfo {
    private final List<String> constructorParametersStr;
    private final List<String> superCallParametersStr;
    private final String constructorBodyStr;


    public ConstructorInfo(
            List<String> constructorParametersStr,
            List<String> superCallParametersStr,
            String constructorBodyStr) {
        this.constructorParametersStr = constructorParametersStr;
        this.superCallParametersStr = superCallParametersStr;
        this.constructorBodyStr = constructorBodyStr;
    }

    public List<String> getConstructorParametersStr() {
        return constructorParametersStr;
    }

    public List<String> getSuperCallParametersStr() {
        return superCallParametersStr;
    }

    public String getConstructorBodyStr() {
        return constructorBodyStr;
    }
}
