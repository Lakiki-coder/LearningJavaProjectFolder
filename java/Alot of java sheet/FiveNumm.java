import java.util.Scanner ;
public class FiveNumm {

public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

System.out.print("Enter five number:");

int num1 = scanner.nextInt();
int num2 = scanner.nextInt();
int num3 = scanner.nextInt();
int num4 = scanner.nextInt();
int num5 = scanner.nextInt();

int negative = 0;
int positive = 0;
int zero = 0;


if(num1 == 0)zero++;
if(num2 == 0)zero++;
if(num3 == 0)zero++;
if(num4 == 0)zero++;
if(num5 == 0)zero++;

System.out.println("the number of zero input is:" + zero);

if(num1 < 0)negative++;
if(num2 < 0)negative++;
if(num3 < 0)negative++;
if(num4 < 0)negative++;
if(num5 < 0)negative++;

System.out.println("the number of negative input is:" + negative);


if(num1 > 0)positive++;
if(num2 > 0)positive++;
if(num3 > 0)positive++;
if(num4 > 0)positive++;
if(num5 > 0)positive++;

System.out.println("the number of positive input is:" + positive);






 }
 }
