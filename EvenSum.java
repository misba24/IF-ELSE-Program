import java.util.Scanner;
public class EvenSum
{
  public static void main(String args[])
 {
  Scanner sc = new Scanner(System.in);

  System.out.println("enter first number:");
  int num1 = sc.nextInt();

  System.out.println("enter two number:");
  int num2 = sc.nextInt();

  if(num1 % 2 == 0 && num2 % 2 == 0)
   {
     int sum = num1 + num2;
     System.out.println("both numbers are even the sum is" +sum);
   }
    else
    {
      System.out.println("both numbers are not even the sum is not calculated");
    }
}
}