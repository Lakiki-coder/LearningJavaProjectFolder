public class TestingFunction2{
public static void main(String [] args){

int i = 3;
int j = 4;

int k = highest(i,j);
System.out.println("the highest is " + k);
}

public static int highest(int number1,int number2){

return(number1 >number2)? number1 : number2;


}
}