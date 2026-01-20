import java.util.Date;
public class MyDate {


    public static void main(String[] args) {

        Date date = new Date();

        long[] times = {
                10_000L,
                100_000L,
                1_000_000L,
                10_000_000L,
                100_000_000L,
                1_000_000_000L,
                10_000_000_000L,
                100_000_000_000L
        };

        for (long time : times) {
            date.setTime(time);
            System.out.println("Elapsed time: " + time + " ms -> " + date.toString());
        }
    }
}

