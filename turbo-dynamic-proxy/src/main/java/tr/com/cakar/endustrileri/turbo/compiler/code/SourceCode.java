package tr.com.cakar.endustrileri.turbo.compiler.code;

import javax.lang.model.element.Modifier;
import javax.lang.model.element.NestingKind;
import javax.tools.JavaFileObject;
import java.io.*;
import java.net.URI;

public class SourceCode implements JavaFileObject {

    private final String className;
    private final String content;
    private final URI uri;

    public SourceCode(String className, String content) {
        this.className = className;
        this.content = content;
        this.uri = URI.create("string:///" + className.replace('.', '/') + Kind.SOURCE.extension);
    }

    @Override
    public Kind getKind() {
        return Kind.SOURCE;
    }

    @Override
    public boolean isNameCompatible(String simpleName, Kind kind) {
        String baseName = simpleName + kind.extension;
        String uriPath = uri.getPath();
        return kind.equals(kind)
                && (baseName.equals(uriPath)
                || uriPath.endsWith("/" + baseName));
    }

    @Override
    public NestingKind getNestingKind() {
        return null;
    }

    @Override
    public Modifier getAccessLevel() {
        return null;
    }

    @Override
    public URI toUri() {
        return uri;
    }

    @Override
    public String getName() {
        return className;
    }

    @Override
    public InputStream openInputStream() throws IOException {
        throw new UnsupportedEncodingException();
    }

    @Override
    public OutputStream openOutputStream() throws IOException {
        throw new UnsupportedEncodingException();
    }

    @Override
    public Reader openReader(boolean ignoreEncodingErrors) throws IOException {
        return new StringReader(content);
    }

    @Override
    public CharSequence getCharContent(boolean ignoreEncodingErrors) throws IOException {
        return content;
    }

    @Override
    public Writer openWriter() throws IOException {
        throw new UnsupportedEncodingException();
    }

    @Override
    public long getLastModified() {
        return 0;
    }

    @Override
    public boolean delete() {
        return false;
    }
}
