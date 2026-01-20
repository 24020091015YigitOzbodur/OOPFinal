public class TestCircleComparable {
    public static void main(String[] args){


        Circle c1=new Circle(5);
        Circle c2=new Circle(3);

        if(c1.compareTo(c2)>0){
            System.out.println("c1 c2'den daha büyüktür. ");
        }
        else if(c1.compareTo(c2)<0){
            System.out.println("c1 c2'den daha küçüktür. ");
        }
        else{
            System.out.println("c1 c2'ye eşittir. ");
        }
    }
}
