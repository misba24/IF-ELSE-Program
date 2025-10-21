class Even
{
   
    void show(int num)
   {
    if(num%2 == 0)
     {
       System.out.println("Even Number");
     }
   }

    public static void main(String args[])
  { 
      Even e = new Even();
        e.show(10);
   }

}