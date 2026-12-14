package com.airtribe.meditrack.util;
import java.io.*;
import java.nio.file.*;
import java.util.*;
public final class CSVUtil {
    private CSVUtil() {}
    public static void write(String path, List<String> rows) throws IOException {
        Path file=Paths.get(path); if (file.getParent()!=null) Files.createDirectories(file.getParent());
        try (BufferedWriter writer=Files.newBufferedWriter(file)) { for (String row: rows) { writer.write(row); writer.newLine(); } }
    }
    public static List<String[]> read(String path) throws IOException {
        List<String[]> result=new ArrayList<String[]>();
        Path file=Paths.get(path); if (!Files.exists(file)) return result;
        try (BufferedReader reader=Files.newBufferedReader(file)) {
            String line; while ((line=reader.readLine())!=null) result.add(line.split(",", -1));
        }
        return result;
    }
    public static String clean(String value) { return value == null ? "" : value.replace(",", " "); }
}
