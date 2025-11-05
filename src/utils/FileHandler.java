package utils;

import java.io.*;
import java.util.*;

public class FileHandler {
    
    public static void writeToFile(String filename, String content) {
        try {
            FileWriter writer = new FileWriter(filename);
            writer.write(content);
            writer.close();
        } catch (IOException e) {
            System.err.println("Error writing to file " + filename + ": " + e.getMessage());
        }
    }
    
    public static String readFromFile(String filename) {
        StringBuilder content = new StringBuilder();
        try {
            File file = new File(filename);
            if (file.exists()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }
                reader.close();
            }
        } catch (IOException e) {
            System.err.println("Error reading from file " + filename + ": " + e.getMessage());
        }
        return content.toString();
    }
    
    public static boolean fileExists(String filename) {
        return new File(filename).exists();
    }
    
    public static void createFileIfNotExists(String filename) {
        try {
            File file = new File(filename);
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.err.println("Error creating file " + filename + ": " + e.getMessage());
        }
    }
}