import java.util.Scanner;
public class GradeEvaluator
{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);// Creating the object of the scanner
        System.out.println("Enter the marks");
        double grade=sc.nextDouble();
        String abc= (grade >=40) ? "Pass" : "Fail";//Using ternary operation
        System.out.println(abc);
    }
}