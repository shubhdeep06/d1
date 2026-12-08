import java.util.Scanner;
public class four {
  public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter your marks :");
    int marks= sc.nextInt();
    if(marks==100){
      System.out.println("out of");
    }
    else if (marks<=99 && marks>=90) {
      System.out.println(" Grade :A");      
    }
    else if(marks>=75 && marks<=89){
      System.out.println(" Grade :B");
    }
    else if(marks>=50 && marks<=74){
      System.out.println(" Grade :c");
    }
    else if(marks>=0 && marks<=49){
      System.out.println(" Fail !!!!!!!!!!");

    }
    else{
      System.out.println(" Invalid number!");
    }
    sc.close();
  }

  
}