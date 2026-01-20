import java.util.ArrayList;
import java.util.Scanner;

public class TestMaxArrayList {
    public static void main(){

        Scanner input=new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        int number=input.nextInt();

        while(number!=0){
            list.add(number);
            number = input.nextInt();
        }

        Integer result= MaxArrayList.max(list);

        System.out.println("En büyük sayı: " + result);





    }


}
