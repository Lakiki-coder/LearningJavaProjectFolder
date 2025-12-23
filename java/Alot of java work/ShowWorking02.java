import java.util.Scanner ;
public class ShowWorking01 {

public static void main(String [] args){
Scanner input = new Scanner(System.in);

System.out.println("Enter number in pound:");
double pond = input.nextDouble();

Double kil = pond * 0.454 ;
System.out.print(pond + " pound is" + kil);

 }
}
