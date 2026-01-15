package tr.com.cakar.endustrileri.turbo.context.bean.proxy;

import tr.com.cakar.endustrileri.turbo.context.annotations.Bean;
import tr.com.cakar.endustrileri.turbo.context.container.bean.BeanContainer;
import tr.com.cakar.endustrileri.turbo.context.resolver.BeanNameResolver;
import tr.com.cakar.endustrileri.turbo.reflections.classes.ClassManager;
import tr.com.cakar.endustrileri.turbo.template.SimpleProxyTemplate;
import tr.com.cakar.endustrileri.turbo.template.info.ConstructorTemplate;
import tr.com.cakar.endustrileri.turbo.template.info.FunctionInfo;
import tr.com.cakar.endustrileri.turbo.util.ProxyMethodUtils;
import tr.com.cakar.endustrileri.turbo.utils.string.QuickStringBuilder;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class ConfigurationProxyTemplate extends SimpleProxyTemplate {

    public ConfigurationProxyTemplate(
            Class<?> targetClass,
            ConstructorTemplate constructorTemplate,
            Set<FunctionInfo> functions) {
        super(targetClass, constructorTemplate, functions);
    }

    public static ConfigurationProxyTemplate of(Class<?> proxyClass, Constructor<?> constructor) {
        Collection<Method> beanCreationMethods = ClassManager.impl().getMethodsAnnotatedBy(proxyClass, Bean.class);
        Set<FunctionInfo> functions = new HashSet<>();
        for (Method beanCreationMethod : beanCreationMethods) {
            String beanNameAsString = "\"" + BeanNameResolver.getBeanNameOfMethod(beanCreationMethod) + "\"";
            String methodBody = new QuickStringBuilder()
                    .line(ProxyMethodUtils.toMethodSignature(beanCreationMethod, true))
                    .newLine(2, "if(this.beanContainer.isBeanExist(", beanNameAsString, ")) {")
                    .newLine(3, "return (", beanCreationMethod.getReturnType().getSimpleName(), ") this.beanContainer.getBeanByName(", beanNameAsString, ");")
                    .newLine(2, "} else {")
                    .newLine(3, "Object bean = super.",ProxyMethodUtils.toMethodCall(beanCreationMethod), ";")
                    .newLine(3, "this.beanContainer.addBean(", beanNameAsString, ", bean);")
                    .newLine(3, "return (",beanCreationMethod.getReturnType().getSimpleName(),") bean;")
                    .newLine(2, "}")
                    .newLine(1, "}")
                    .toString();
            Set<Class<?>> usedTypes = new HashSet<>();
            usedTypes.add(beanCreationMethod.getReturnType());
            for (Class<?> parameterType : beanCreationMethod.getParameterTypes()) {
                usedTypes.add(parameterType);
            }
            functions.add(new FunctionInfo(methodBody, usedTypes));
        }
        ConstructorTemplate constructorTemplate = new ConstructorTemplate();
        constructorTemplate.addProxyVariable(BeanContainer.class, "beanContainer");
        Parameter[] parameters = constructor.getParameters();
        for (Parameter parameter : parameters) {
            constructorTemplate.addSuperVariable(parameter.getType(), parameter.getName());
        }
        return new ConfigurationProxyTemplate(proxyClass, constructorTemplate, functions);
    }


}
