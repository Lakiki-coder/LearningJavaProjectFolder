import java.util.Scanner ;
public class ShowWorking9 {

public static void main(String[] args){
Scanner input = new Scanner(System.in);

System.out.println("Enter the amount of water in kilograms:");
double kilo = input.nextDouble();

System.out.println("Enter the initial temperature:");
double temp = input.nextDouble();

System.out.println("Enter the final temperature:");
double temps = input.nextDouble();

double Q = kilo * (temps - temp) ;
 Q = Q * 4184 ;

System.out.print("the energy needed is:" + Q);

 }
}