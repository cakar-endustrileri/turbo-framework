package tr.com.cakar.endustrileri.turbo.context.beans.property;

public class SubProperty1 {

    private String subProperty1;
    private String subProperty2;

    public static SubProperty1 of(String subProperty1,String subProperty2){
        SubProperty1 instance = new SubProperty1();
        instance.subProperty1 = subProperty1;
        instance.subProperty2 = subProperty2;
        return instance;
    }

    public String getSubProperty1() {
        return subProperty1;
    }

    public void setSubProperty1(String subProperty1) {
        this.subProperty1 = subProperty1;
    }

    public String getSubProperty2() {
        return subProperty2;
    }

    public void setSubProperty2(String subProperty2) {
        this.subProperty2 = subProperty2;
    }
}
