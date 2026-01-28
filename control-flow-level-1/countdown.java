import java.util.Scanner;
class countdown{
public static void main(String []args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter countdown");
int c = sc.nextInt();
for(int i=c;i>=1;i--)
{
System.out.println(c);
c--;
}
}
} 
