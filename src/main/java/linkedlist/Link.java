package linkedlist;

import java.util.Map;

public class Link {

    public Map<String, String> item;
    public Link next;

    public Link(Map<String, String> item) {

        this.item = item;
        next = null;

    }

}
