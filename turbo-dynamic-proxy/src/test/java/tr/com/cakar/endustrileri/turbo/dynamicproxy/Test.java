package tr.com.cakar.endustrileri.turbo.dynamicproxy;

public class Test extends TestBase {

    private final Integer dependency1;
    private final String dependency2;

    public Test(Integer dependency1, String dependency2) {
        this.dependency1 = dependency1;
        this.dependency2 = dependency2;
    }


    public void f1() {
        System.out.println("f1: [" + dependency1 + " " + dependency2 + "]");
    }

    public Object f4(String param1, String param2) {
        return "f4 [" + param1 + "," + param2 + "]";
    }

    @Override
    public void f9() {
        super.f9();
    }

    public Test self() {
        System.out.println("this is self");
        return this;
    }
}
