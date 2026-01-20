import java.util.ArrayList;
import java.util.Scanner;

public class DistinctNumbers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("10 sayi gir:");

        for (int i = 0; i < 10; i++) {
            int number = input.nextInt();

            if (!list.contains(number)) {
                list.add(number);
            }
        }

        System.out.println("Farkli sayi sayisi: " + list.size());
        System.out.println("Farkli sayilar:");

        for (int n : list) {
            System.out.print(n + " ");
        }



    }
}
