interface DeliveryCharge {
public void calculateCharge ();
public void displayDeliveryDetails();
public class Delivery {
   String ID;
   int Distance;
   
   Delivery(String ID, int Distance) {
      this.ID = ID;
      this.Distance = Distance;
      }
     }
     
 class LocalDelivery extends Delivery implements DeliveryCharge  {
   
      LocalDelivery(String ID, int Distance) {
         super (ID, Distance);
        }
        
     public void calculateCharge() {
double tCharge = Distance *10 ;
System.out.println("Total Charge:" + tCharge);
   }
   
    public void displayDeliveryDetails() {
      System.out.println("Order ID:" + ID + "Distance: " + Distance + "Delivery Type: Local Delivery");
      }
    }
    
class ExpressDelivery extends Delivery implements DeliveryCharge  {
   
      ExpressDelivery(String ID, int Distance) {
         super (ID, Distance);
        }
        
       public void calculateCharge() {
double tCharge = Distance *20 ;
System.out.println("Total Charge:" + tCharge);

   }
   
    public  void displayDeliveryDetails() {
      System.out.println("Order ID:" + ID + "Distance: " + Distance  + "Delivery Type: Express Delivery");
      }
    }
    
class Main {
public static void main (String [] args) {
   DeliveryCharge ref;
   
   System.out.println("Showing Local Delivery");
      ref = new LocalDelivery("LD-004", 7);
     ref.calculateCharge();
     ref.displayDeliveryDetails();
     
     System.out.println("Showing Express Delivery");
      ref = new LocalDelivery("ED-018", 5);
     ref.calculateCharge();
     ref.displayDeliveryDetails();
     }
   }
  }

     
    
    
    
        
        