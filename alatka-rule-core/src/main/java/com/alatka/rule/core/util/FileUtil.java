package com.alatka.rule.core.util;

import com.alatka.rule.core.support.FileWrapper;

import java.io.*;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystem;
import java.nio.file.*;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 文件工具类
 *
 * @author ybliu
 */
public class FileUtil {

    public static List<FileWrapper> getFileSystemFilesContent(String path, String suffix) {
        return buildFilesContent(Paths.get(path), suffix);
    }

    public static List<FileWrapper> getClasspathFilesContent(String classpath, String suffix, ClassLoader classLoader) {
        URL url = classLoader.getResource(classpath);
        if (url == null) {
            throw new IllegalArgumentException("can not find classpath: " + classpath);
        }

        try {
            if (url.toURI().getScheme().equals("file")) {
                return buildFilesContent(Paths.get(url.toURI()), suffix);
            }

            if (url.toURI().getScheme().equals("jar")) {
                try (FileSystem fs = FileSystems.newFileSystem(url.toURI(), Collections.emptyMap(), classLoader)) {
                    // springboot '/BOOT-INF/classes'
                    Path path = Files.exists(fs.getPath("/BOOT-INF/classes")) && !classpath.startsWith("META-INF") ?
                            fs.getPath("/BOOT-INF/classes", classpath) : fs.getPath(classpath);
                    return buildFilesContent(path, suffix);
                }
            }
            throw new IllegalArgumentException("illegal scheme, classpath: " + classpath);

        } catch (URISyntaxException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static List<FileWrapper> buildFilesContent(Path path, String suffix) {
        try (Stream<Path> stream = Files.list(path)) {
            return stream.filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().endsWith(suffix))
                    .map(p -> {
                        try {
                            return new FileWrapper(Files.readAllBytes(p), p.getFileName().toString());
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    })
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getFileContent(String name, boolean classpath) {
        try (InputStream inputStream = classpath ?
                FileUtil.class.getClassLoader().getResourceAsStream(name) : new FileInputStream(name);
             InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
             BufferedReader bufferedReader = new BufferedReader(reader)) {

            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                sb.append(line);
            }
            return sb.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}