package hashproject;

import java.util.Random;

public class CollisionExperiment {

    public static void main(String[] args) {

        int[] sizes = {1000,5000,10000};

        Random rand = new Random();

        for(int size : sizes){

            HashTable table = new HashTable(10007);

            for(int i=0;i<size;i++){

                int id = rand.nextInt(1000000);

                table.insert(id,new Product(id,"P"+id,50));
            }

            System.out.println("Dataset: "+size);
            System.out.println("Collisions: "+table.getCollisions());
            System.out.println("----------------");
        }
    }
}