import java.util.ArrayList;
import java.util.Scanner;

public class TestShuffle {


    public static void main(String[] args){

        Scanner input=new Scanner(System.in);
        ArrayList<Integer> list= new ArrayList<>();

        System.out.println("Sayilari girin 0 ile bitir");

        int number =input.nextInt();

        while(number!=0){
            list.add(number);
            number=input.nextInt();
        }
        ShuffleArrayList.shuffle(list);

        System.out.print("Karistirilmis liste: ");

        for(int n:list){
            System.out.println(n+" ");
        }







    }




}
