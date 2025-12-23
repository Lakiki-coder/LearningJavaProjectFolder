import java.util.Scanner ;
public class Freestyle2{

public static void main(String [] args){
Scanner input = new Scanner(System.in);

System.out.print("Enter num in feet:");
double fit = input.nextDouble();

double conv = fit * 0.305;
System.out.print("feet is:" + conv);

}
}