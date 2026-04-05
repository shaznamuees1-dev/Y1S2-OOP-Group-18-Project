package crudhandler;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ParseStringToLinkedList {

    public LinkedList<Map<String, String>> parseStringToLinkedList(String input) {

        LinkedList<Map<String, String>> resultList = new LinkedList<>();

        // Remove the outer square brackets
        input = input.trim();
        if (input.startsWith("[") && input.endsWith("]")) {
            input = input.substring(1, input.length() - 1).trim();
        } else {
            throw new IllegalArgumentException("Invalid input format: Input must start with '[' and end with ']'");
        }

        // Split the string into individual map entries
        List<String> mapStrings = splitMapEntries(input);

        // Process each map entry
        for (String mapString : mapStrings) {
            Map<String, String> map = parseMapString(mapString);
            resultList.add(map);
        }

        return resultList;
    }

    public List<String> splitMapEntries(String input) {
        List<String> result = new ArrayList<>();

        // Pattern to match map entries: {...}, taking into account nested braces
        Pattern pattern = Pattern.compile("\\{[^{}]*\\}");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            result.add(matcher.group());
        }

        return result;
    }

    public Map<String, String> parseMapString(String mapString) {
        Map<String, String> map = new HashMap<>();

        // Remove the curly braces
        if (mapString.startsWith("{") && mapString.endsWith("}")) {
            mapString = mapString.substring(1, mapString.length() - 1).trim();
        } else {
            throw new IllegalArgumentException("Invalid map format: Map entry must start with '{' and end with '}'");
        }

        // Split by commas not inside quotes
        String[] entries = mapString.split(",\\s*");

        for (String entry : entries) {
            String[] keyValue = entry.split("=", 2);
            if (keyValue.length == 2) {
                String key = keyValue[0].trim();
                String value = keyValue[1].trim();
                map.put(key, value);
            }
        }

        return map;
    }

}