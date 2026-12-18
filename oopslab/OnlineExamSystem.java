import java.util.Scanner;
enum Result{
   PASS,
   FAIL,
   ABSENT
}
class Student{
   private String usn;
   private String name;
   private Integer marks;
   private Result resultStatus;
   public Student(String usn, String name, int rawMarks){
      this.usn=usn;
      this.name=name;
      this.marks=rawMarks;
   }
   public void calculateResult(){
      if(this.marks==-1)
         this.resultStatus=Result.ABSENT;
      else if(this.marks>=40)
         this.resultStatus=Result.PASS;
      else
         this.resultStatus=Result.FAIL;
   }
   public void displayResult(){
      int unboxedMarks=this.marks;
      System.out.println("Examination Reult");
      System.out.println("USN: "+usn);
      System.out.println("Name: "+name);
      if(resultStatus==Result.ABSENT)
         System.out.println("Marks: N/A(Absent)");
      else
         System.out.println("Marks: "+unboxedMarks);
      System.out.println("Result Status: "+resultStatus);
   }
}
public class OnlineExamSystem{
   public static void main(String[] args){
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter Student USN:");
      String name=sc.nextLine();
      System.out.println("Enter Student name:");
      String usn=sc.nextLine();
      System.out.println("Enter Marks(Enter -1 for Absent): ");
      int inputMarks=sc.nextInt();
      Student std=new Student(usn, name, inputMarks);
      std.calculateResult();
      std.displayResult();
   }
}