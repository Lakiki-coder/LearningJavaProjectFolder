/**
Student Registration App

Create a Student class with fields: name, age, department.

Use a constructor to initialize the details.

Allow multiple students to be added.

Display all registered students.

**/
import java.util.ArrayList ;

import java.util.List ;

import java.util.Scanner ;

import java.util.Arrays ;

public class studentApp {

public class StudentDetails {

String names;

int subjects;

int positions;

double scores;

public StudentDetails(String name, int subject, int position, double score){

names = name ;

subjects = subject ;

positions = position ;

scores = score ;

}

/*public double getTotalScore(){
} */
}



public static void main(String [] arg){

Scanner input = new Scanner(System.in);

List<StudentDetails> studentDetails = new ArrayList<>();


System.out.print("Enter nunmber of student? ");

int userInput1 = input.nextInt();

System.out.print("Enter number of subject they offer? ");

int userInput2 = input.nextInt();


int [][] grade = new int[userInput1][userInput2];

int [] total = new int[userInput1];

int[] average = new int [userInput1];

for(int count = 0; count < grade.length; count++){

for(int counter = 0; counter < grade[count].length; counter++){


System.out.println("Enter score for student: " + (count + 1));

System.out.println("Enter score for subject: " + (counter + 1));

int userInput3 = input.nextInt();

System.out.println("Saving >>>>>>>>>>>>>>>>>>\nSaved successfully");

System.out.println("\n\n");

while (userInput3 < 0 || userInput3 > 100) {

System.out.println("invalid input\ninput must be less than 100 and greater than 0\n");

userInput3 = input.nextInt();


}
total[count] += userInput3;
grade[count][counter] = userInput3 ;

}
average[count] = total[count] / userInput2 ;

}
//System.out.println(Arrays.toString(average));
//System.out.println(Arrays.toString(total));
//System.out.println(Arrays.deepToString(grade));

int [] position = new int [userInput1] ;
for(int count = 0; count < grade.length; count++){

position[count] = 1 ;

for(int counter = 0; counter < grade.length; counter++){

if(total[counter] > total[count]){

position[count]++; 

}
}
}
//System.out.println(Arrays.toString(position));

System.out.println("=============================================================================");
System.out.print("STUDENT \t\t");

for(int count = 0; count < userInput2; count++){
System.out.print("SUB" + (count + 1) + "\t");

}

System.out.println("TOT \t AVE \t POS");

System.out.println("=============================================================================");

for(int count = 0; count < grade.length; count++){

System.out.println("Student: " + (count + 1) + "\t");

for(int counter = 0; counter < grade[count].length; counter++){

System.out.print(grade[count][counter] + "\t");
}

}
}
}