import java.util.Scanner;
class factorial
{
public static void main(String[] args)
{
Scanner scanner=new Scanner(System.in);
System.out.println("Enter a number:");
int n=scanner.nextInt();
int fact=1;
if(n==0){
System.out.println("0!=1");
}else{
for(int i=n; i>0; i--){
	fact=fact*i;
}
System.out.println(n+"!="+fact);
}
scanner.close();
}
}