public class TriangleType
{
  void determineType(int side1,int side2, int side3)
   {
     if(side1 == side2 && side2 == side3 && side1 == side3)
      {
        System.out.println("The triangle is Equilateral");
      }
       else if(side1 == side2 || side2 == side3 || side1 == side3)
       {
        System.out.println("The triangle is Isosceles");
      }
       else
       {
        System.out.println("The triangle is Scalene");
      }
    }
     public static void main(String args[])
      {
        TriangleType t = new TriangleType();
         t.determineType(7,9,5);
      }

}