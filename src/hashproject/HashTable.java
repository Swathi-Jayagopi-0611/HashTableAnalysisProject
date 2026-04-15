package hashproject;

public class HashTable {

    private HashNode[] table;
    private int size;
    private int collisions = 0;

    public HashTable(int size) {
        this.size = size;
        table = new HashNode[size];
    }

    private int hashFunction(int key) {
        return key % size;
    }

    public int getCollisions() {
        return collisions;
    }

    public void insert(int key, Product value) {

        int index = hashFunction(key);

        HashNode newNode = new HashNode(key, value);

        if (table[index] == null) {
            table[index] = newNode;
        } else {

            collisions++;

            HashNode current = table[index];

            while (current.next != null)
                current = current.next;

            current.next = newNode;
        }
    }

    public Product search(int key) {

        int index = hashFunction(key);

        HashNode current = table[index];

        while (current != null) {

            if (current.key == key)
                return current.value;

            current = current.next;
        }

        return null;
    }

    public void delete(int key) {

        int index = hashFunction(key);

        HashNode current = table[index];
        HashNode prev = null;

        while (current != null) {

            if (current.key == key) {

                if (prev == null)
                    table[index] = current.next;
                else
                    prev.next = current.next;

                return;
            }

            prev = current;
            current = current.next;
        }
    }

    public void printTableStructure() {

        for (int i = 0; i < size; i++) {

            System.out.print("Bucket " + i + ": ");

            HashNode current = table[i];

            while (current != null) {
                System.out.print(current.key + " -> ");
                current = current.next;
            }

            System.out.println("null");
        }
    }
}