import java.util.Arrays;
import java.util.Random;

public class TestStopWatch {

    public static void main(){

        int[] numbers=new int[100000];
        Random random=new Random();

        for(int i=0;i<numbers.length;i++){
            numbers[i]=random.nextInt();
        }

        StopWatch stopwatch=new StopWatch();

        Arrays.sort(numbers);

        stopwatch.stop();

        System.out.println("Gecen Zaman: "+stopwatch.getElapsedTime()+" milisaniye");








    }





}
