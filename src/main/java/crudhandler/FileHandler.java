package crudhandler;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class FileHandler {

    private String filePath;

    public FileHandler(String path, String fileName) {

        String platform = System.getProperty("os.name").toLowerCase();

        if (platform.contains("mac os x") || platform.contains("linux")) {

            filePath = path + "/" + fileName + ".txt";

        } else {

            filePath = path + "\\" + fileName + ".txt";

        }

    }

    public void writeToFile(String content) throws IOException {
        try {
            // Using Files class from java.nio.file package
            Files.write(Paths.get(filePath), content.getBytes(),
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
            throw e;
        }
    }

    public String readFromFile() throws IOException {
        try {
            // Using Files class from java.nio.file package
            byte[] bytes = Files.readAllBytes(Paths.get(filePath));
            String content = new String(bytes);
            return content;
        } catch (IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
            throw e;
        }
    }

    public boolean checkFileExists() {

        File file = new File(filePath);
        return file.exists();

    }

    public void createFile() throws IOException {
        try {
            // Using Files class from java.nio.file package
            Files.write(Paths.get(filePath), "[]".getBytes(),
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.err.println("Error creating new file: " + e.getMessage());
            throw e;
        }
    }

}
