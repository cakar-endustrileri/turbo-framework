package tr.com.cakar.endustrileri.turbo.compiler;


import tr.com.cakar.endustrileri.turbo.compiler.code.ByteCode;
import tr.com.cakar.endustrileri.turbo.compiler.code.SourceCode;

import javax.tools.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FastCompiler {

    private final static Pattern PACKAGE_PATTERN = Pattern.compile("^\\s*package\\s+([\\w\\.]+);", Pattern.MULTILINE);
    private final static Pattern CLASS_PATTERN = Pattern.compile("\\s*(?:public|protected|private|static|abstract|final)?\\s*(class|interface)\\s+(\\w+)", Pattern.MULTILINE);

    private final Map<String, ByteCode> byteCodesMappedByNames;
    private final JavaCompiler javac;
    private final FastClassLoader classLoader;
    private final FastFileManager fileManager;

    public FastCompiler() {
        this.byteCodesMappedByNames = new HashMap<>();
        this.javac = ToolProvider.getSystemJavaCompiler();
        this.classLoader = new FastClassLoader(
                ClassLoader.getSystemClassLoader(),
                this.byteCodesMappedByNames);
        this.fileManager = new FastFileManager(
                javac.getStandardFileManager(null, null, null),
                this.classLoader,
                this.byteCodesMappedByNames
        );
    }

    public Class<?> compileClass(String source) throws ClassNotFoundException {
        List<SourceCode> sourceCodes = new ArrayList<>();
        String fullClassName = getFullName(source);
        sourceCodes.add(new SourceCode(fullClassName, source));
        javac.getTask(
                        null,
                        this.fileManager,
                        null,
                        null,
                        null,
                        sourceCodes)
                .call();
        return this.classLoader.loadClass(fullClassName);
    }

    private String getFullName(String source){
        Matcher packageMatcher = PACKAGE_PATTERN.matcher(source);
        Matcher classMatcher = CLASS_PATTERN.matcher(source);
        if(classMatcher.find()){
            String result = classMatcher.group(2);
            if(packageMatcher.find()){
                result = packageMatcher.group(1) + "." + result;
            }
            return result;
        }
        return null;
    }



    private static class FastFileManager extends ForwardingJavaFileManager<JavaFileManager> {

        private final FastClassLoader classLoader;
        private final Map<String, ByteCode> byteCodesMappedByNames;

        protected FastFileManager(
                JavaFileManager fileManager,
                FastClassLoader classLoader,
                Map<String, ByteCode> byteCodesMappedByNames) {
            super(fileManager);
            this.classLoader = classLoader;
            this.byteCodesMappedByNames = byteCodesMappedByNames;
        }

        @Override
        public ClassLoader getClassLoader(Location location) {
            return classLoader;
        }

        @Override
        public JavaFileObject getJavaFileForOutput(
                Location location,
                String className,
                JavaFileObject.Kind kind,
                FileObject sibling) throws IOException {
            ByteCode byteCode = new ByteCode(className);
            this.byteCodesMappedByNames.put(className,byteCode);
            return byteCode;
        }
    }

    private static class FastClassLoader extends ClassLoader {
        private final Map<String, ByteCode> byteCodesMappedByNames;

        protected FastClassLoader(
                ClassLoader parent,
                Map<String, ByteCode> byteCodesMappedByNames) {
            super(parent);
            this.byteCodesMappedByNames = byteCodesMappedByNames;
        }

        @Override
        protected Class<?> findClass(String name) throws ClassNotFoundException {
            if (!byteCodesMappedByNames.containsKey(name)) {
                return super.findClass(name);
            }
            byte[] byteCode = byteCodesMappedByNames.get(name).getByteCode();
            return defineClass(name, byteCode, 0, byteCode.length);
        }
    }
}
