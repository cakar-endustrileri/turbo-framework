package tr.com.cakar.endustrileri.turbo.reflections.packages.scanner;

import tr.com.cakar.endustrileri.turbo.utils.ObjectUtils;

import java.io.File;
import java.io.IOException;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class PackageScanner {

    private PackageScanner(){}

    public static Collection<Class<?>> scanPackages(String... packages) throws ClassNotFoundException {
        final Map<String, Class<?>> classMap = new HashMap<>();
        if (ObjectUtils.isNotEmpty(packages)) {
            for (String packagePrefix : packages) {
                scanPackage(packagePrefix, classMap);
            }
        }
        return classMap.values();
    }

    private static void scanPackage(String pckgname, Map<String, Class<?>> classMap) throws ClassNotFoundException {
        try {
            final ClassLoader cld = Thread.currentThread().getContextClassLoader();
            if (cld == null)
                throw new ClassNotFoundException("Can't get class loader.");
            final Enumeration<URL> resources = cld.getResources(pckgname.replace('.', '/'));
            URLConnection connection;
            for (URL url; resources.hasMoreElements() && ((url = resources.nextElement()) != null); ) {
                try {
                    connection = url.openConnection();
                    if (connection instanceof JarURLConnection) {
                        checkJarFile((JarURLConnection) connection, pckgname, classMap);
                    } else {
                        checkDirectory(new File(URLDecoder.decode(url.getPath(), "UTF-8")), pckgname, classMap);
                    }
                } catch (final IOException ioex) {
                    throw new ClassNotFoundException("IOException was thrown when trying to get all resources for " + pckgname, ioex);
                }
            }
        } catch (final NullPointerException ex) {
            throw new ClassNotFoundException(pckgname + " does not appear to be a valid package (Null pointer exception)", ex);
        } catch (final IOException ioex) {
            throw new ClassNotFoundException("IOException was thrown when trying to get all resources for " + pckgname, ioex);
        }
    }

    private static void checkDirectory(File directory, String pckgname, Map<String, Class<?>> classMap) throws ClassNotFoundException {
        File tmpDirectory;
        if (directory.exists() && directory.isDirectory()) {
            final String[] files = directory.list();
            for (final String file : files) {
                if (file.endsWith(".class")) {
                    try {
                        Class<?> clazz = Class.forName(pckgname + '.' + file.substring(0, file.length() - 6));
                        classMap.put(clazz.getName(), clazz);
                    } catch (final NoClassDefFoundError e) {
                        e.printStackTrace();
                    }
                } else if ((tmpDirectory = new File(directory, file)).isDirectory()) {
                    checkDirectory(tmpDirectory, pckgname + "." + file, classMap);
                }
            }
        }
    }

    private static void checkJarFile(JarURLConnection connection, String pckgname, Map<String, Class<?>> classMap) throws ClassNotFoundException, IOException {
        final JarFile jarFile = connection.getJarFile();
        final Enumeration<JarEntry> entries = jarFile.entries();
        String name;
        for (JarEntry jarEntry = null; entries.hasMoreElements() && ((jarEntry = entries.nextElement()) != null); ) {
            name = jarEntry.getName();
            if (name.contains(".class")) {
                name = name.substring(0, name.length() - 6).replace('/', '.');
                if (name.contains(pckgname)) {
                    try {
                        Class<?> clazz = Class.forName(name);
                        classMap.put(clazz.getName(), clazz);
                    } catch (NoClassDefFoundError e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

}
