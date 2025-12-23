import java.util.Scanner;
public class ShowWorking4 {

public static void main(String[] args) {
Scanner scan = new Scanner(System.in);

System.out.print("Enter the number of minutes: ");
int numbers = scan.nextInt();

int total = numbers / (60 * 24 * 365);
System.out.print(numbers + "minutes is approximately" + total);

if(number %1 != 0){
number = number * 365;
}
System.out.print("and" + number );


}
}

