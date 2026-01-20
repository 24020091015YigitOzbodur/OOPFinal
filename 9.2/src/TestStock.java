public class TestStock {
    public static void main(){

        Stock Stock=new Stock("ORCL","ORACLE CORPORATION");
        Stock.previousClosingPrice=34.5;
        Stock.currentPrice=34.35;


    System.out.println("degisim yuzdesi:"+ Stock.getChangePercent() + "%");


    }
}
