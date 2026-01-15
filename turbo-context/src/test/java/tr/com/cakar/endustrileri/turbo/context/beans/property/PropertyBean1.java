package tr.com.cakar.endustrileri.turbo.context.beans.property;

public class PropertyBean1 {

    private String property1;
    private SubProperty1 sub1;

    public static PropertyBean1 of(String property1, String subProperty1, String subProperty2) {
        PropertyBean1 instance = new PropertyBean1();
        instance.property1 = property1;
        instance.sub1 = SubProperty1.of(subProperty1, subProperty2);
        return instance;
    }

    public String getProperty1() {
        return property1;
    }

    public void setProperty1(String property1) {
        this.property1 = property1;
    }

    public SubProperty1 getSub1() {
        return sub1;
    }

    public void setSub1(SubProperty1 sub1) {
        this.sub1 = sub1;
    }
}
