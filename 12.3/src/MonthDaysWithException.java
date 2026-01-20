import java.util.Scanner;
import java.util.InputMismatchException;

public class MonthDaysWithException {
    public static void main(String[] args){

        String[] months = {
                "Ocak ", "Şubat ", "Mart ", "Nisan ",
                "Mayıs ", "Haziran ", "Temmuz ", "Ağustos ",
                "Eylül ", "Ekim ", "Kasım ", "Aralık "
        };

        int[] days = {
                31, 28, 31, 30,
                31, 30, 31, 31,
                30, 31, 30, 31
        };

        Scanner input=new Scanner(System.in);
        boolean continueInput=true;

        while(continueInput){
            try{
                System.out.println("1 ile 12 arasında bir sayı giriniz.");
                int number=input.nextInt();

                System.out.println(
                        months[number-1]+days[number-1]+ " Gündür. "
                );
                continueInput=false;
            }
            catch(InputMismatchException ex){
                System.out.println("Tekrar dene.");
                input.nextLine();
            }
            catch(ArrayIndexOutOfBoundsException ex){
                System.out.println("Yanlis sayi.");
                continueInput=false;
            }
        }
    }
}
