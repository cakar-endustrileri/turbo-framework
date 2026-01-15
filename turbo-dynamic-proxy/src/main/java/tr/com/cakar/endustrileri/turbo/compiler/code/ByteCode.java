package tr.com.cakar.endustrileri.turbo.compiler.code;

import javax.lang.model.element.Modifier;
import javax.lang.model.element.NestingKind;
import javax.tools.JavaFileObject;
import java.io.*;
import java.net.URI;

public class ByteCode implements JavaFileObject {

    private final String className;
    private final URI uri;
    private final ByteArrayOutputStream byteArrayOutputStream;

    public ByteCode(String className) {
        this.className = className;
        this.uri = URI.create(className);
        byteArrayOutputStream = new ByteArrayOutputStream();
    }

    public byte[] getByteCode(){
        return this.byteArrayOutputStream.toByteArray();
    }

    @Override
    public Kind getKind() {
        return Kind.CLASS;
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
        return byteArrayOutputStream;
    }

    @Override
    public Reader openReader(boolean ignoreEncodingErrors) throws IOException {
        throw new UnsupportedEncodingException();
    }

    @Override
    public CharSequence getCharContent(boolean ignoreEncodingErrors) throws IOException {
        throw new UnsupportedEncodingException();
    }

    @Override
    public Writer openWriter() throws IOException {
        return new OutputStreamWriter(byteArrayOutputStream);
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
