import java.util.Date;
public class MyDate {

    int year;
    int month;
    int day;

    public MyDate(){
        Date date = new Date();
        this.year = date.getYear() + 1900;
        this.month = date.getMonth() + 1;
        this.day = date.getDate();
    }
    public MyDate(int year,int month,int day){
        Date date= new Date();
        this.year=year;
        this.month=month;
        this.day=day;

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
