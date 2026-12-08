import java.util.Scanner;
public class thir {

  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter your name :");
    String name= sc.next();
    System.out.println("enter your age :");
    int age= sc.nextInt();
    System.out.println("enter your height :");
    double height= sc.nextDouble();

    System.out.println("name: "+name);
    System.out.println("age: "+age);
    System.out.println("height: "+height);

    sc.close();

  }

}
