package tr.com.cakar.endustrileri.turbo.dynamicproxy;

import tr.com.cakar.endustrileri.turbo.builder.DynamicProxyBuilder;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) throws Exception
    {
        Test testProxy = DynamicProxyBuilder.withClass(Test.class, 1, "Dep-2")
                .withMethod(void.class, "f1", new Class[]{}).bind(exchange -> {
                    System.out.println("p1");
                    exchange.next();
                    System.out.println("p1 end");
                })
                .withMethod(void.class, "f1", new Class[]{}).bind(exchange -> {
                    System.out.println("p2");
                    exchange.next();
                    System.out.println("p2 end");
                })
                .build();

        testProxy.f1();
    }
}
