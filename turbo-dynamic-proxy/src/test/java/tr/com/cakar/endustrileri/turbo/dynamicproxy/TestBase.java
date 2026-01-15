package tr.com.cakar.endustrileri.turbo.dynamicproxy;

public class TestBase {

    public void f9(){
        System.out.println("f9");
    }

    public Object f10(String param1,String param2){
        return "f10 [" + param1 + "," + param2 + "]";
    }
}
