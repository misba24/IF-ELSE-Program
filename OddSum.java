import java.util.Scanner;
public class OddSum
{
  public static void main(String args[])
   {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter first number:");
    int num1 = sc.nextInt();
    System.out.println("Enter two number:");
    int num2 = sc.nextInt();

   if(num1 %2!=0 && num2 % 2 != 0)
    {
      int sum = num1 + num2;
      System.out.println("The numbers are odd, the sum will be" +sum);
    }
     else
    {
      System.out.println("The numbers are not odd, the sum will be not calculated");
    }
   }
}