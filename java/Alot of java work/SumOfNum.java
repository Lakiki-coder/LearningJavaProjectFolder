import java.util.Scanner;
public class SumOfNum {

public static void main(String [] args) {
Scanner input = new Scanner(System.in);

System.out.println("Enter first number:");
int num1 = input.nextInt();

System.out.println("Enter second number:");
int num2 = input.nextInt();

System.out.println("Enter third number:");
int num3 = input.nextInt();

System.out.print("Enter sum of the numbers");
int num4 = input.nextInt();



int sumOfNum = num1 + num2 + num3;

if(num4 == sumOfNum){
System.out.println(sumOfNum + " Is correct"  );
  }else {
System.out.print("Incorrct Answer");
  }
 }
}

