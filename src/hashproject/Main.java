package hashproject;

public class Main {

    public static void main(String[] args) {

        HashTable table = new HashTable(10);

        table.insert(101, new Product(101,"Laptop",1200));
        table.insert(102, new Product(102,"Phone",800));
        table.insert(103, new Product(103,"Tablet",500));

        System.out.println("Search result:");
        System.out.println(table.search(102));

        table.delete(102);

        System.out.println("After deletion:");
        System.out.println(table.search(102));
    }
}