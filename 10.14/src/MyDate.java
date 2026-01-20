import java.util.GregorianCalendar;
public class MyDate {

    int year,month,day;

    public MyDate(){
        GregorianCalendar calendar = new GregorianCalendar();
        this.year=calendar.get(GregorianCalendar.YEAR);
        this.month=calendar.get(GregorianCalendar.MONTH)+1;
        this.day=calendar.get(GregorianCalendar.DAY_OF_MONTH);
    }
    public MyDate(long elapsedTime){
        GregorianCalendar calendar= new GregorianCalendar();
        calendar.setTimeInMillis(elapsedTime);

        this.year = calendar.get(GregorianCalendar.YEAR);
        this.month = calendar.get(GregorianCalendar.MONTH) + 1;
        this.day = calendar.get(GregorianCalendar.DAY_OF_MONTH);

    }
    public int getYear(){
        return year;
    }
    public int getMonth(){
        return month;
    }
    public int getDay(){
        return day;
    }




}
