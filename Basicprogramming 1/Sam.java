import java.util.Scanner;
class Sam{
public static void main(String []args)
{
Scanner sc = new Scanner (System.in);
System.out.println("number got in maths");
int a = sc.nextInt();
System.out.println("number got in phy");
int b = sc.nextInt();
System.out.println("number got in chem");
int c = sc.nextInt();
double avg = (a+b+c)/3;
System.out.println("avg marks is "+avg);
}
}


