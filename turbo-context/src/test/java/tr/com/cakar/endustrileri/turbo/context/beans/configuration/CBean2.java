package tr.com.cakar.endustrileri.turbo.context.beans.configuration;

public class CBean2 {

    private final CBean1 cBean1;

    public CBean2(CBean1 cBean1) {
        this.cBean1 = cBean1;
    }

    public CBean1 getcBean1() {
        return cBean1;
    }
}
