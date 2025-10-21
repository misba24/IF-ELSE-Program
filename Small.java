//Write a Program to accept two number and find smallest no
import java.util.Scanner;

public class Small
{
  public static void main(String args[])
   {
     Scanner sc = new Scanner(System.in);
     
     System.out.println("Enter first element:");
     int num1 = sc.nextInt();

     System.out.println("Enter second element:");
     int num2 = sc.nextInt();

    if(num1 < num2)
      {
        System.out.println(num1 + "it is small number");
      }
       else if(num2 < num1)
        {
          System.out.println(num2 + "it is large number");
        }
          else
          {
           System.out.println("both numbers are same");
          }
   }
}

