import java.util.Scanner;
public class Swapping {
 public static void main(String [] args){
 Scanner scan = new Scanner(System.in);
System.out.println("Enter first number");
 int v = scan.nextInt();
 System.out.println("Enter second number");
  int z = scan.nextInt();

v = v + z;
z = v - z;
v = v - z;

System.out.println("The value of first integer after swap is: " + v);
System.out.println("The value of second integer after swap is: " + z);

}
}