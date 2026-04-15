package hashproject;

public class HashTableTestCases {

    public static void main(String[] args) {

        HashTable table = new HashTable(10);

        table.insert(1,new Product(1,"Laptop",1000));
        table.insert(2,new Product(2,"Phone",700));
        table.insert(3,new Product(3,"Tablet",400));

        System.out.println("Search Test:");
        System.out.println(table.search(2));

        table.delete(2);

        if(table.search(2)==null)
            System.out.println("Delete Test Passed");

        table.insert(10,new Product(10,"Camera",600));
        table.insert(20,new Product(20,"Printer",200));
        table.insert(30,new Product(30,"Speaker",100));

        System.out.println("Collision Test:");
        System.out.println(table.search(20));
    }
}