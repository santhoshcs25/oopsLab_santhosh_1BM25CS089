import java.util.Scanner;
import java.util.InputMismatchException;
class SeatAlreadyBookedException extends Exception{
   SeatAlreadyBookedException(String message){
      super(message);
   }
}
class reservation{
   int[] s=new int[10];
   void reserve_seat(int sno) throws SeatAlreadyBookedException, IllegalArgumentException{
      if(sno<1 || sno>50){
         throw new IllegalArgumentException("Invalid seat number. Enter seat number between 1 and 50");
      }
      int i;
      for(i=0;i<=s.length;i++){
         if(s[i]==sno)
            throw new SeatAlreadyBookedException("This seat is already booked");
      }
      s[i+1]=sno;
      System.out.println("Seat "+sno+" is booked successfully");
   }
   public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      reservation r=new reservation();
      try{
         System.out.println("Enter seat number[1-100]: ");
         int sno=sc.nextInt();
         r.reserve_seat(sno);
      }
      catch(InputMismatchException e){
         System.out.println("Incorrect user input! Enter an integer[1-100]");
      }
      catch(IllegalArgumentException e){
         System.out.println(e.getMessage());
      }
      catch(SeatAlreadyBookedException e){
         System.out.println(e.getMessage());
      }
      finally{
         System.out.println("Your seat is booked successfully.");
      }
   }
}