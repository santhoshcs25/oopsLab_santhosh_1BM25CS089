abstract class EnergySource{
   int sid;
   String sname;
   float energy_generated;
   abstract float CalcEffi();
}
class SolarEnergy extends EnergySource{
   float CalcEffi(){
      return (energy_generated/5000)*100;
   }
   void display1(){
      System.out.println("Source id: "+sid);
      System.out.println("Source name: "+sname);
      System.out.println("Energy Generated: "+energy_generated+"kW");      
   }
}
class WindEnergy extends EnergySource{
   float CalcEffi(){
      return (energy_generated/8000)*100;
   }
   void display2(){
      System.out.println("Source id: "+sid);
      System.out.println("Source name: "+sname);
      System.out.println("Energy Generated: "+energy_generated+"kW");      
   }
}
class energy{
   public static void main(String[] args){
      SolarEnergy e1;
      WindEnergy e2;
      e1=new SolarEnergy();
      e2=new WindEnergy();
      e1.sid=12;
      e1.sname="Solar bulb";
      e1.energy_generated=8.5f;
      e1.display1();
      System.out.println("Efficiency: "+e1.CalcEffi());
      e2.sid=5;
      e2.sname="Wind mill";
      e2.energy_generated=30f;
      e2.display2();
      System.out.println("Efficiency: "+e2.CalcEffi());   
   }
}