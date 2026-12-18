import java.util.Scanner;
class student{
	int usn;
	String name;
	void Accept(){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter USN: ");
		usn =sc.nextInt();
      sc.nextLine();
		System.out.print("Enter your name: ");
		name=sc.nextLine();
	}
	void Display(){
		System.out.println("USN: "+usn);
		System.out.println("Name "+name);
	}
	public static void main(String[] args){
		student s1=new student();
		s1.Accept();
		student s2=new student();
		s2.Accept();
		student s3=new student();
		s3.Accept();
		System.out.println("Student Details");
		s1.Display();
      s2.Display();
      s3.Display();
	}
}