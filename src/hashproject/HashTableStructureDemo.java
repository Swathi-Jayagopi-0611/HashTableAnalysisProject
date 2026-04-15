package hashproject;

public class HashTableStructureDemo {

    public static void main(String[] args) {

        HashTable table = new HashTable(10);

        table.insert(10,new Product(10,"Camera",600));
        table.insert(20,new Product(20,"Printer",200));
        table.insert(30,new Product(30,"Speaker",100));
        table.insert(15,new Product(15,"Keyboard",50));
        table.insert(25,new Product(25,"Mouse",30));

        table.printTableStructure();
    }
}