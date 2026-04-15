package hashproject;

public class HashNode {

    int key;
    Product value;
    HashNode next;

    public HashNode(int key, Product value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}