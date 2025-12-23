public class SecondLargest3{
public static void main(String [] args){

int [] array = {10,2,4,15,14,21};

int largest = 0;
int secondLargest = 0;

for(int count =0; count < array.length; count++){

if(array[count] > largest){
 largest = array[count];
}
}
for (int counter = 0; counter < array.length; counter++){
if(largest == array[counter]){
continue;
}
if(array[counter] > secondLargest){
secondLargest = array[counter];
}
}
System.out.println("This is the econd largest number" + secondLargest);
}
}

