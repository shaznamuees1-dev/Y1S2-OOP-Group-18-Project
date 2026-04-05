package core.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.UUID;

public class CoreUtils {

    public static String getDateAndTime(String format) {
        // Define the ZoneId for Colombo (GMT+5:30)
        ZoneId colomboZone = ZoneId.of("Asia/Colombo");

        // Get current date and time in Colombo timezone
        ZonedDateTime colomboDateTime = ZonedDateTime.now(colomboZone);

        // Format the date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return colomboDateTime.format(formatter);
    }

    public static String getDateAndTime() {
        // Default format: yyyy-MM-dd HH:mm:ss
        return getDateAndTime("yyyy-MM-dd HH:mm:ss");
    }

    public static int generateRandomNumber() {
        // Define the range for 9-digit numbers
        int min = 100000000;
        int max = 999999999;

        return min + (int)(Math.random() * ((max - min) + 1));
    }

    public static int generateRandomNumber4() {
        // Define the range for 4-digit numbers
        int min = 1000;
        int max = 9999;

        return min + (int)(Math.random() * ((max - min) + 1));
    }

    public static String generateRandomID() {

        return UUID.randomUUID().toString();

    }

    // Method to save a Map to a JSON file
    public static void saveMapToJsonFile(Map<String, Object> map, String filePath) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(map, writer);
            System.out.println("JSON saved to " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to read a JSON file into a Map
    public static Map<String, Object> readJsonFileToMap(String filePath) {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

}
