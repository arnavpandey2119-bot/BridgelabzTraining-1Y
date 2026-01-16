import java.util.Scanner;
class conversion{
public static void main(String []args)
{
Scanner sc = new Scanner (System.in);
System.out.println("enter kilometer");
double k = sc.nextDouble();
System.out.println("convert kilometers in miles");
double miles = k*1.6;
System.out.println("Calculate the conversion "+miles);

}
}