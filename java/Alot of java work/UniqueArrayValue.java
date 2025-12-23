import java.util.Arrays ;

public class UniqueArrayValue{

public static void main(String [] args){

int [] request = {2,4,5,5,6,7,7,8,8,8,7};

System.out.print(Arrays.toString(uniqueValueInArrays(request)));
}

public static int [] uniqueValueInArrays(int [] value){

int [] uniqueValue = new int[value.length];

int count = 0;

int counter = 0;


for(int i = 0; i < value.length; i++){


for(int j = 0; j <= i; j++){

if(uniqueValue[i] == value[j])
continue;

uniqueValue[counter] = value[i];
counter++;

}
}
 return uniqueValue;

}
}
