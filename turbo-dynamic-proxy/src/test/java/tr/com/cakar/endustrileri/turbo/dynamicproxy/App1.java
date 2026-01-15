package tr.com.cakar.endustrileri.turbo.dynamicproxy;

import tr.com.cakar.endustrileri.turbo.compiler.FastCompiler;
import tr.com.cakar.endustrileri.turbo.template.SimpleProxyTemplate;
import tr.com.cakar.endustrileri.turbo.template.info.ConstructorTemplate;
import tr.com.cakar.endustrileri.turbo.template.info.FunctionInfo;
import tr.com.cakar.endustrileri.turbo.util.ProxyMethodUtils;
import tr.com.cakar.endustrileri.turbo.utils.string.QuickStringBuilder;

import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

public class App1 {

    public static void main(String[] args) throws Exception {
        ConstructorTemplate constructorTemplate = new ConstructorTemplate();

        constructorTemplate.addSuperVariable(Integer.class, "superVar1");
        constructorTemplate.addSuperVariable(String.class, "superVar2");

        constructorTemplate.addProxyVariable(Test.class, "self");

        constructorTemplate.setPostConstructBody("      // This is post construct body.");

        Set<FunctionInfo> functions = new HashSet<>();
        Method[] declaredMethods = Test.class.getDeclaredMethods();
        for (Method method : declaredMethods) {
            String methodStr = new QuickStringBuilder()
                    .line(ProxyMethodUtils.toMethodSignature(method, true))
                    .tab(2).newLine("System.out.println(\"", method.getName(), "-Proxy\");")
                    .tab(2)
                    .ifLine(!void.class.equals(method.getReturnType()), "return ")
                    .line("super.", method.getName(), "(")
                    .mapAndAssociateWordsBy(method.getParameters(), ",", (parameter) -> parameter.getName())
                    .newLine(");")
                    .tab(1).line("}")
                    .toString();
            functions.add(new FunctionInfo(methodStr, null));
        }

        SimpleProxyTemplate proxyTemplate = new SimpleProxyTemplate(Test.class, constructorTemplate, functions);

        System.out.println(proxyTemplate.toTemplate());

        Class<?> proxyClass = new FastCompiler().compileClass(proxyTemplate.toTemplate());

        Test self = new Test(10,"20");

        Test testProxy = (Test) proxyClass.getConstructors()[0].newInstance(self, 10, "50");

        Test self1 = testProxy.self();


    }
}
