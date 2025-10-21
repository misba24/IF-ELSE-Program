class Odd
{
  void show(int num)
   {
     if(num % 2 != 0)
      {
        System.out.println("Odd Number");
      }
   }
    public static void main(String args[])
     {
       Odd o = new Odd();
       o.show(11);
     }
}