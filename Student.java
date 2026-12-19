import java.util.Scanner;
   public class Student{
      public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
      System.out.println("Student Name");
       String name=sc.nextLine();
      System.out.println("Roll Number");
        int roll=sc.nextInt();
    System.out.println("Enter 1 subject marks:");
      int mark1=sc.nextInt();
    System.out.println("Enter 2 sub ject marks:");
      int mark2=sc.nextInt();
    System.out.println("Enter 3 subject marks:");
      int mark3=sc.nextInt();
        int total=mark1+mark2+mark3;
        double average=total/3.0;
     System.out.println("\nStudent Name: " +name);
     System.out.println("Roll Number: " +roll);
     System.out.println("Total Marks: " +total);
     System.out.println("Average: " +average);
   }
}