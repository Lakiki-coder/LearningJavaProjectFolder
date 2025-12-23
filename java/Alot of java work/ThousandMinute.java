import java.util.Scanner ;
public class ThousandMinute {

public static void main(String[] args){
Scanner input = new Scanner(System.in);

System.out.println("Enter minutes");
int time = input.nextInt();

int a = time/(60 * 24 * 365);
int b = time * (60 * 24 * 365);
int c = a - b;
int remainDay = c/(60 * 24);

System.out.println(time + "minutes is" + newTime "year and" + remainDay);

 }
}