package hashproject;

import java.util.Random;

public class ExperimentRunner {

    public static void main(String[] args) {

        int[] sizes = {1000,10000,50000,100000};

        Random rand = new Random();

        for(int size : sizes){

            HashTable table = new HashTable(10007);

            long start = System.nanoTime();

            for(int i=0;i<size;i++){

                int id = rand.nextInt(1000000);

                table.insert(id,new Product(id,"P"+id,50));
            }

            long time = System.nanoTime()-start;

            System.out.println("Dataset: "+size+" Insert Time: "+time);
        }
    }
}