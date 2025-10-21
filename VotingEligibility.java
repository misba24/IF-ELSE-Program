import java.util.Scanner;
public class VotingEligibility
{
  void checkEligibility(int age)
   {
    if(age >= 18)
     {
       System.out.println("Eligible for vote");
     }
     else
     {
      System.out.println("not Eligible for vote");
     }
   }
     public static void main(String args[])
    {
      VotingEligibility v = new VotingEligibility();
        v.checkEligibility(19);
    }
}