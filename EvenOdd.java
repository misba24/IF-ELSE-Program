class EvenOdd
{
  void show(int num)
   {
     if(num % 2 == 0)
       {
         System.out.println("Even number");
       }
    else
       {
         System.out.println("Odd number");
       }
   }
     public static void main(String args[])
       {
         EvenOdd e = new EvenOdd();
         e.show(10);
         e.show(11);
       }
}