package tr.com.cakar.endustrileri.turbo.template;

import tr.com.cakar.endustrileri.turbo.dynamicproxy.ProxyAction;
import tr.com.cakar.endustrileri.turbo.dynamicproxy.ProxyExchange;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;
import tr.com.cakar.endustrileri.turbo.template.info.ConstructorInfo;
import tr.com.cakar.endustrileri.turbo.template.info.MethodInfo;
import tr.com.cakar.endustrileri.turbo.utils.string.QuickStringBuilder;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.*;

public abstract class AbstractProxyTemplate {

    protected static final String ADD_BASE_STEP_METHOD_TEMPLATE = """
            private void addBaseStep(String key,ProxyAction baseStep){
                    if(!proxyActionsMappedByMethodSignatures.containsKey(key)){
                        proxyActionsMappedByMethodSignatures.put(key,new ArrayList<>());
                    }
                    proxyActionsMappedByMethodSignatures.get(key).add(baseStep);
                }
            """;

    protected final Class<?> sourceClass;
    protected final String proxyClassPostFix;
    protected final String proxyClassPackage;
    protected final Set<String> imports;
    protected final Set<String> methodDefinitions;
    protected final Set<String> baseSteps;
    protected final String proxyClassName;
    protected final String sourceClassName;


    protected AbstractProxyTemplate(
            Class<?> sourceClass,
            String proxyClassPostFix,
            String proxyClassPackage
    ) {
        this.sourceClass = sourceClass;
        this.proxyClassPostFix = proxyClassPostFix;
        this.proxyClassPackage = proxyClassPackage;
        this.proxyClassName = sourceClass.getSimpleName() + proxyClassPostFix;
        this.sourceClassName = sourceClass.getSimpleName();
        this.methodDefinitions = new HashSet<>();
        this.baseSteps = new HashSet<>();
        this.imports = new HashSet<>();
        addMethodDefinitions();
        addDefaultImports();
    }

    protected abstract List<String> variables();
    protected abstract ConstructorInfo constructor();
    protected abstract String methodCallStr();

    public String toTemplate(){
        ConstructorInfo constructorInfo = constructor();
        constructorInfo.getConstructorParametersStr().add("Map<String, List<ProxyAction>> proxyActionsMappedByMethodSignatures");
        return new QuickStringBuilder()
                .newLine("package ", proxyClassPackage, ";")
                .nl()
                .lines(imports)
                .nl()
                .nl()
                .newLine("public class ", proxyClassName, " extends ", sourceClassName, " {")
                .tab().nl()
                .tab().newLine("private final Map<String, List<ProxyAction>> proxyActionsMappedByMethodSignatures;")
                .linesWithTabsAndAssociateBy(variables(),1,";\n")
                .nl()
                .tab().newLine("public ", proxyClassName, "(")
                .linesWithTabsAndAssociateBy(constructorInfo.getConstructorParametersStr(),3,",")
                .tab(2).newLine(") {")
                .tab(2).line("super(").associateWordsBy(constructorInfo.getSuperCallParametersStr(),",").newLine(");")
                .nl()
                .tab(2).newLine("this.proxyActionsMappedByMethodSignatures = proxyActionsMappedByMethodSignatures;")
                .tab(2).newLine(constructorInfo.getConstructorBodyStr())
                .nl()
                .lines(baseSteps)
                .tab(1).newLine("}")
                .nl()
                .tab().newLine(ADD_BASE_STEP_METHOD_TEMPLATE)
                .nl()
                .lines(this.methodDefinitions)
                .newLine("}")
                .toString();
    }

    private void addDefaultImports(){
        addImports(sourceClass);
        addImports(List.class);
        addImports(Map.class);
        addImports(ArrayList.class);
        addImports(ProxyAction.class);
        addImports(ProxyExchange.class);
    }

    private void addMethodDefinitions(){
        Collection<Method> allDeclaredMethods = ClassManager.impl().getAllDeclaredMethods(this.sourceClass);
        for(Method method : allDeclaredMethods){
            MethodInfo methodInfo = new MethodInfo(method);
            this.methodDefinitions.add(createProxyMethodStr(methodInfo));
            this.baseSteps.add(createAddBaseStepStr(methodInfo));
        }
    }

    private String createProxyMethodStr(MethodInfo methodInfo) {
        String returnStr = "";
        String lasPart = ";";
        QuickStringBuilder parameterDefinitions = new QuickStringBuilder();
        QuickStringBuilder parameterValues = new QuickStringBuilder();
        if(methodInfo.hasReturnType()){
            returnStr = "return (" + methodInfo.getReturnTypeSimpleName() + ") ";
            lasPart = ".getResult();";
        }
        if(methodInfo.hasParameters()){
            for (Parameter parameter : methodInfo.getMethodParameters()) {
                parameterDefinitions.line(parameter.getType().getSimpleName()," ",parameter.getName(), ",");
                parameterValues.line(",",parameter.getName());
                addImports(parameter.getType());
            }
            parameterDefinitions.setLength(parameterDefinitions.length() - 1);
        }
        addImports(methodInfo.getReturnType());
        return new QuickStringBuilder()
                .tab(1).newLine("@Override")
                .tab(1).newLine("public ",methodInfo.getReturnTypeSimpleName(), " ", methodInfo.getMethodName() , "(", parameterDefinitions.toString() , ") {")
                .tab(2).newLine("String methodKey = \"",methodInfo.getMethodKey(),"\";")
                .tab(2).newLine("List<ProxyAction> proxyActions = proxyActionsMappedByMethodSignatures.get(methodKey);")
                .tab(2).newLine(returnStr, "ProxyExchange.of(methodKey,proxyActions",parameterValues.toString(),").next()",lasPart)
                .tab(1).newLine("}")
                .toString();
    }

    private String createAddBaseStepStr(MethodInfo  methodInfo) {


        QuickStringBuilder parameterPassStr = new QuickStringBuilder();
        if(methodInfo.hasParameters()){
            for(int i = 0 ; i < methodInfo.getMethodParameters().length ; i++){
                parameterPassStr.line( "exchange.getParamAs(",i,"),");
            }
            parameterPassStr.removeLastChars(1);
        }


        String baseStep = "exchange -> "
                + (methodInfo.hasReturnType() ? "exchange.setResult(" : "")
                + methodCallStr() + "." + methodInfo.getMethodName() + "(" + parameterPassStr + ")"
                + (methodInfo.hasReturnType() ? ")" : "");

        return new QuickStringBuilder().tab(2)
                .line("addBaseStep(\"",methodInfo.getMethodKey(),"\", ",baseStep,");")
                .toString();

    }


    protected void addImports(Class<?> anyType){
        if(!anyType.isPrimitive()){
            imports.add("import " + anyType.getName() + ";");
        }
    }




}
