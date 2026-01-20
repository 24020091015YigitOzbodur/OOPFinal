import java.util.ArrayList;
import java.util.Random;

public class ShuffleArrayList {


    public static void shuffle(ArrayList<Integer> list){

        Random rand= new Random();

        for(int i=0;i<list.size();i++){
            int randomIndex=rand.nextInt(list.size());

            int temp= list.get(i);

            list.set(i,list.get(randomIndex));
            list.set(randomIndex,temp);
        }
    }



}
