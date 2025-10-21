public class GradeCalculator
{ 
  void calculateGrade(int score)
   {
    if(score > 90)
     {
       System.out.println("A");
     }
      else if(score >= 80  && score <= 89)
       {
         System.out.println("B");
       }
        else if(score >= 70  && score <= 79)
       {
         System.out.println("C");
       }
        else if(score >= 60  && score <= 69)
       {
         System.out.println("D");
       }
        else 
       {
         System.out.println("F");
       }
     }
      public static void main(String args[])
       {
         GradeCalculator g = new GradeCalculator();
         g.calculateGrade(91);
         g.calculateGrade(45);
	g.calculateGrade(60);
	g.calculateGrade(54);
	g.calculateGrade(75);
}

}