import java.util.Scanner ;
public class ShowWorking5 {

public static void main(String [] args){
Scanner scan = new Scanner(System.in);

System.out.print("Enter invesment amount:");
double invest = scan.nextDouble();

System.out.print("Enter annual interest rate:");
double interest = scan.nextDouble();

System.out.print("Enter number of years:");
double years = scan.nextDouble();

double monthlyInterestrate = 
double rate = Math.pow((1 + monthlyInterestrate), interest * 12);
double fiv = invest * annrate;

System.out.print("Accumulated value is:" + fiv);

}
}