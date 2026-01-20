import java.util.Scanner;
public class MonthDays {

    public static void main(String[] args) {
        String[] months = {
                "ocak", "şubat", "mart", "nisan", "mayıs",
                "haziran", "temmuz", "ağustos", "eylül",
                "ekim", "kasım", "aralık"
        };

        int[] days = {
                31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
        };

        Scanner input = new Scanner(System.in);

        System.out.println("1 ile 12 arasında bir sayı girin. ");
        int number = input.nextInt();

        System.out.println(
                months[number-1]+days[number-1]+days + "gündür"
        );

        try{
            System.out.println(
                    months[number-1]+ days + "gündür"
            );
        }
        catch(ArrayIndexOutOfBoundsException ex){
            System.out.println("Yanlis sayi");
        }

    }
}
