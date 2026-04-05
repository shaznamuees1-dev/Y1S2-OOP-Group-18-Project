package linkedlist;

import crudhandler.FileHandler;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class LinkedListHandler {

    private Link first;
    private String path;
    private String fileName;
    private FileHandler fh;

    public LinkedListHandler() throws Exception {

        this.first = null;

    }

    public LinkedListHandler(String path, String fileName) throws Exception {

        this.path = path;
        this.fileName = fileName;

        fh = new FileHandler(path, fileName);
        String contentStr = fh.readFromFile();

        ParseStringToLinkedList pstll = new ParseStringToLinkedList();
        List<String> ll = pstll.parseStringToLinkedList(contentStr);

        for (String mapString : ll) {
            Map<String, String> map = pstll.parseMapString(mapString);
            insertFirst(map);
        }


    }

    public void insertFirst(Map<String, String> data) throws Exception {

        Link newLink = new Link(data);
        newLink.next = first;
        first = newLink;

        save();

    }

    public Link find(String keyField, String key) throws Exception {

        Link current = first;

        while (current != null) {

            if (Objects.equals(current.item.get(keyField), key)) {

                return current;

            }

            current = current.next;

        }

        return null;

    }

    public Link delete(String keyField, String key) throws Exception {

        Link current = first;
        Link previous = first;

        while (current != null) {

            if (current == first && Objects.equals(current.item.get(keyField), key)) {

                Link temp = first;
                first = first.next;
                return temp;

            }

            current = current.next;

            if (Objects.equals(current.item.get(keyField), key)) {

                previous.next = current.next;
                current.next = null;

                return current;

            }

            previous = previous.next;

        }

        return null;

    }

    public List<Link> traverse() throws Exception {

        Link current = first;

        List<Link> ll = new java.util.ArrayList<>();

        while (current != null) {

            ll.add(current);
            current = current.next;

        }

        return ll;

    }

    private void save() throws Exception {

        Link current = first;
        StringBuilder contentString = new StringBuilder("[");

        while (current != null) {

            contentString.append(current.item.toString());
            if (current.next != null) {
                contentString.append(", ");
            }

            current = current.next;

        }

        contentString.append("]");
        String content = contentString.toString();

        fh.writeToFile(content);

    }

    public Link getFirst() {
        return first;
    }

}
