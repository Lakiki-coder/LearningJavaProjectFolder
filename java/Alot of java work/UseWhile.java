import java.util.Scanner;
  public class UseWhile {

 public static void main(String [] args) {
  Scanner input = new Scanner(System.in);

System.out.print("Enter score");
 int score = input.nextInt();

int largest = score;
int secondLargest = -2147483648;
int count = 0;

while (score <= 4){
 System.out.print("Enter score");
score = input.nextInt();

if(score > largest)
  largest = score;

if(score > largest && score < secondLargest)
   secondLargest = score;
count++;

System.out.println("the largest is:" + largest);
System.out.println("the secondLrgest is:" + secondLargest);

  }
 }
}
