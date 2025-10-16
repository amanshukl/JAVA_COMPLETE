package ARRAYS;
import java.util.*;

public class Basics {
    public static void main(String[]args){
        //creating an array
        // int marks[] = new int[50];
    //     int numbers[] = {1,2,3,4,5,6,7,8,9};
    //     String fruits[] = {"apple","mango","banana","grapes"};
    // 
    int marks[] = new int[100];

    Scanner sc = new Scanner(System.in);
    marks[0] = sc.nextInt();//phy
    marks[1] = sc.nextInt();//chem
    marks[2] = sc.nextInt();//math

        System.out.println("phy marks: "+marks[0]);
        System.out.println("chem marks: "+marks[1]);
        System.out.println("math marks: "+marks[2]);

        int percentage = (marks[0]+marks[1]+marks[2])/3;
        System.out.println("Percentage :"+percentage);




    
}
}