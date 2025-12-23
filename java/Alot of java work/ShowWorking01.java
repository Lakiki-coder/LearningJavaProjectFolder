import java.util.Scanner ;
public class ShowWorking01 {

public static void main(String[] args){
Scanner input = new Scanner(System.in);

System.out.println("Enter the driving distance:");
double dis = input.nextDouble();

System.out.println("Enter the miles per gallon:");
double gal = input.nextDouble();

System.out.println("Enter price per gallon:");
double gall = input.nextDouble();

double drum = dis * gall / gal ;
System.out.print("the cost of driving is:" + drum);

 }
}
