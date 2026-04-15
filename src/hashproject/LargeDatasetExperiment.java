package hashproject;

import java.util.Random;

public class LargeDatasetExperiment {

    public static void main(String[] args) {

        int[] sizes = {10000,50000,100000,500000};

        Random rand = new Random();

        for(int size : sizes){

            HashTable table = new HashTable(200003);

            long start = System.currentTimeMillis();

            for(int i=0;i<size;i++){

                int id = rand.nextInt(10000000);

                table.insert(id,new Product(id,"P"+id,50));
            }

            long time = System.currentTimeMillis()-start;

            System.out.println("Dataset: "+size+" Time: "+time+" ms");
        }
    }
}