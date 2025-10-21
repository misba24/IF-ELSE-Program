public class TemperatureClassifier
{
  void classifyTemperature(double temperature)
   {
     if(temperature<=0)
      {
       System.out.println("Freezing");
      }
     else if(temperature > 0 && temperature <= 10)
      {
       System.out.println("cold");
      }
      else if(temperature >= 11 && temperature <= 20)
      {
       System.out.println("cool");
      }
      else if(temperature >= 21 && temperature <= 30)
      {
       System.out.println("warm");
      }
      else 
      {
       System.out.println("hot");
      }
   }
     public static void main(String args[])
      {
        TemperatureClassifier t = new TemperatureClassifier();
        t.classifyTemperature(-5);
        t.classifyTemperature(25);
        t.classifyTemperature(4);
        t.classifyTemperature(14);
        t.classifyTemperature(35);
      }
}