package crudhandler;

import java.io.IOException;
import java.util.LinkedList;
import java.util.Map;

public class CRUDHandler {

    private String path;
    private String fileName;
    private boolean fileExist;
    FileHandler fh;

    public CRUDHandler(String path, String fileName) throws IOException {

        this.path = path;
        this.fileName = fileName;

        fh = new FileHandler(this.path, this.fileName);

        if (fh.checkFileExists()) {
            fileExist = true;
        } else {
            throw new IOException("Specified file does not exists.");
        }


    }

    public CRUDHandler() throws IOException  {

        this.path = null;
        this.fileName = null;
        fileExist = false;

    }


    public void newFile(String path, String fileName) throws IOException {

        if (fileExist) {
            throw new IOException("Cannot create new file when there is a file already associated with the object.");
        }

        this.path = path;
        this.fileName = fileName;

        fh = new FileHandler(this.path, this.fileName);

        fh.createFile();

        fileExist = true;

    }

    public void cleanWrite(Map<String, String> data) throws IOException {

        if (!fileExist) {
            throw new IOException("No file associated with the object.");
        }

        String llStr;

        LinkedList<Map<String, String>> ll = new LinkedList<Map<String, String>>();

        ll.add(data);

        llStr = ll.toString();

        fh.writeToFile(llStr);

    }

    public LinkedList<Map<String, String>> readLL() throws IOException {

        if (!fileExist) {
            throw new IOException("No file associated with the object.");
        }

        String llStr;

        LinkedList<Map<String, String>> ll = new LinkedList<Map<String, String>>();

        llStr = fh.readFromFile();

        ParseStringToLinkedList pstll = new ParseStringToLinkedList();

        if (llStr != null) {
            ll = pstll.parseStringToLinkedList(llStr);
        }

        return ll;

    }

    public void putRecord(Map<String, String> data) throws IOException {

        if (!fileExist) {
            throw new IOException("No file associated with the object.");
        }

        LinkedList<Map<String, String>> ll = new LinkedList<Map<String, String>>();

        String llStr;

        ll = readLL();

        ll.add(data);

        llStr = ll.toString();

        fh.writeToFile(llStr);

    }

    public String findValue(String keyFieldName, String key, String requiredField) throws IOException {

        if (!fileExist) {
            throw new IOException("No file associated with the object.");
        }

        LinkedList<Map<String, String>> ll = new LinkedList<Map<String, String>>();

        ll = readLL();

        for (Map<String, String> record : ll) {

            if (record.get(keyFieldName) != null && record.get(keyFieldName).equals(key)) {
                return record.get(requiredField);
            }

        }

        return null;
    }


    public Map<String, String> findRecord(String keyFieldName, String key) throws IOException {

        if (!fileExist) {
            throw new IOException("No file associated with the object.");
        }

        LinkedList<Map<String, String>> ll = new LinkedList<Map<String, String>>();

        ll = readLL();

        for (Map<String, String> record : ll) {

            if (record.get(keyFieldName) != null && record.get(keyFieldName).equals(key)) {
                return record;
            }

        }

        return null;
    }


    public boolean updateRecord(String keyFieldName, String key, Map<String, String> values) throws IOException {

        if (!fileExist) {
            throw new IOException("No file associated with the object.");
        }

        LinkedList<Map<String, String>> ll = new LinkedList<Map<String, String>>();

        ll = readLL();

        for (Map<String, String> record : ll) {

            if (record.get(keyFieldName) != null && record.get(keyFieldName).equals(key)) {

                record.putAll(values);

                String llStr = ll.toString();
                fh.writeToFile(llStr);
                return true;

            }

        }

        return false;

    }

    public boolean deleteRecord(String keyFieldName, String key) throws IOException {

        if (!fileExist) {
            throw new IOException("No file associated with the object.");
        }

        LinkedList<Map<String, String>> ll = new LinkedList<Map<String, String>>();

        ll = readLL();

        for (Map<String, String> record : ll) {

            if (record.get(keyFieldName) != null && record.get(keyFieldName).equals(key)) {

                ll.remove(record);

                String llStr = ll.toString();
                fh.writeToFile(llStr);

                return true;

            }

        }

        return false;

    }

}
