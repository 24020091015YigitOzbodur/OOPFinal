public class IllegalTriangleException extends Exception{


    public IllegalTriangleException(){
        super("geçersiz üçgen kenarları");
    }
    public IllegalTriangleException(String message){
        super(message);
    }



}
