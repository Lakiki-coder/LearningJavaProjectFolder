import java.util.Scanner ;
public class ShowWorking {

public static void main(String [] args){
Scanner input = new Scanner(System.in);

System.out.print("Enter vel in m/s");
double speed = input.nextDoouble();

System.out.print("Enter acc in m/s*s");
double distance = input.nextDouble();

double l1 = speed * speed/2 *distance;
System.out.print("The minimum runway lenght is :" l1;)

}
}