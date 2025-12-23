import java.util.Scanner;
public class FutureInvestment {

public static void main(String[] args){
Scanner input = new Scanner(System.in);

System.out.print("Enter investment amount: ");
double investmentAmount = input.nextDouble();

System.out.print("Enter annual interest rate: ");
double annual InterestRate = input.nextDouble();

double monthly InterestRate = annual InterestRate / 1200;
System.out.print("Enter number of years: ");

int numberOfYears input.nextInt();
double futureInvestmentValue =

investment Amount * Math.pow(1 + monthlyInterestRate, numberOfYe
System.out.print("Accumulated value is $ " + futureInvestmentValue);
}
}