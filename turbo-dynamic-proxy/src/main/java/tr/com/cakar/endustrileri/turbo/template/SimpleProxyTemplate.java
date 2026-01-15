package tr.com.cakar.endustrileri.turbo.template;

import tr.com.cakar.endustrileri.turbo.template.info.ConstructorTemplate;
import tr.com.cakar.endustrileri.turbo.template.info.FunctionInfo;
import tr.com.cakar.endustrileri.turbo.template.info.VariableInfo;
import tr.com.cakar.endustrileri.turbo.utils.ObjectUtils;
import tr.com.cakar.endustrileri.turbo.utils.string.QuickStringBuilder;

import java.util.*;
import java.util.stream.Collectors;

public class SimpleProxyTemplate {

    public static final String POST_CONSTRUCTOR_NAME = "postConstruct";
    private final Class<?> targetClass;
    private final ConstructorTemplate constructorTemplate;
    private final Set<FunctionInfo> functions;
    private final Set<String> imports;
    private final String target;
    private final String proxyPackage;
    private final String proxyClass;

    public SimpleProxyTemplate(
            Class<?> targetClass,
            ConstructorTemplate constructorTemplate,
            Set<FunctionInfo> functions) {
        this.targetClass = targetClass;
        this.constructorTemplate = constructorTemplate;
        this.functions = functions;

        this.imports = new HashSet<>();
        addImport(targetClass);

        target = targetClass.getSimpleName();
        proxyPackage = targetClass.getPackageName() + ".proxy";
        proxyClass = target + "Proxy";
    }

    public String toTemplate() {
        String constructor = toConstructorTemplate();
        String functions = toFunctions();
        return new QuickStringBuilder()
                .newLine("package ",proxyPackage,";")
                .nl()
                .lines(imports)
                .nl()
                .newLine("public class ",proxyClass, " extends ", target, " {")
                .nl()
                .linesWithTabs(toDefineProxyVariables(),1)
                .nl()
                .newLine(constructor)
                .ifNewLine(hasPostConstruct(),toPostConstructor())
                .line(functions)
                .line("}")
                .toString();
    }

    private List<String> toDefineProxyVariables(){
        return constructorTemplate.getProxyVariables()
                .stream()
                .map(it -> "private final " + it.getType().getSimpleName() + " " + it.getName() + ";")
                .collect(Collectors.toList());
    }

    private String toConstructorTemplate(){
        List<String> passVariables = new ArrayList<>();
        List<String> setPassVariables = new ArrayList<>();
        List<String> superVariables = new ArrayList<>();
        for(VariableInfo variableInfo : constructorTemplate.getProxyVariables()){
            passVariables.add(variableInfo.getType().getSimpleName() + " " + variableInfo.getName());
            setPassVariables.add("this." + variableInfo.getName() + " = " + variableInfo.getName() + ";");
            addImport(variableInfo.getType());
        }
        for(VariableInfo variableInfo : constructorTemplate.getSuperVariables()){
            passVariables.add(variableInfo.getType().getSimpleName() + " " + variableInfo.getName());
            superVariables.add(variableInfo.getName());
            addImport(variableInfo.getType());
        }
        return new QuickStringBuilder()
                .tab(1).newLine("public ", proxyClass,"(")
                .linesWithTabsAndAssociateBy(passVariables, 3, ",")
                .tab(2).newLine(") {")
                .tab(2).line("super(").associateWordsBy(superVariables, ",").newLine(");")
                .linesWithTabs(setPassVariables, 2)
                .ifNewLine(hasPostConstruct(),2,POST_CONSTRUCTOR_NAME,"();")
                .tab(1).newLine("}")
                .toString();

    }

    private String toPostConstructor(){
        if(hasPostConstruct()){
            addImports(constructorTemplate.getPostConstructUsedTypes());
            return new QuickStringBuilder()
                    .tab(1).newLine("private final void ", POST_CONSTRUCTOR_NAME , "() {")
                    .newLine(constructorTemplate.getPostConstructBody())
                    .tab(1).newLine("}")
                    .toString();
        }
        return "";
    }

    private String toFunctions(){
        QuickStringBuilder quickStringBuilder = new QuickStringBuilder();
        if(ObjectUtils.isNotEmpty(functions)){
            functions.forEach(function -> {
                addImports(function.getUsedTypes());
                quickStringBuilder.newLine(function.getFunctionStr())
                        .nl();
            });
        }
        return quickStringBuilder.toString();
    }

    private void addImport(Class<?> anyType) {
        if (!anyType.isPrimitive()) {
            String importStr = anyType.getName();
            if (anyType.isMemberClass()) {
                importStr = importStr.replaceAll("\\$", ".");
            }
            imports.add("import " + importStr + ";");
        }
    }

    private void addImports(Collection<Class<?>> anyTypes){
        if(ObjectUtils.isNotEmpty(anyTypes)){
            anyTypes.forEach(this::addImport);
        }
    }

    private boolean hasPostConstruct() {
        return ObjectUtils.isNotEmpty(constructorTemplate.getPostConstructBody());
    }

}
