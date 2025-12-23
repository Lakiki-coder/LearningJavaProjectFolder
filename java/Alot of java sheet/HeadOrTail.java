import java.util.Scanner;
public class HeadOrTail {

public static void main(String [] args) {
Scanner input = new Scanner(System.in);

System.out.print("Enter 0 for Head and 1 for Tail");
int hT = input.nextInt();

int head = 0;
int tail = 1;

if(hT == 0){
System.out.println("flip result is head");

}else if(hT == 1) {
System.out.println("flip result is tail");

}else if(hT < 0 ) || (hT >1 );{
System.out.println("try again");

}else {
System.out.print("flip result is invalid");
  }
 }
}