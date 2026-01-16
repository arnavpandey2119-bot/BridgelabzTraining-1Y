import java.util.Scanner;
class profit{
public static void main(String []args)
{
Scanner sc = new Scanner (System.in);
System.out.println("enter Cost Price");
double CP = sc.nextDouble();
System.out.println("Enter Selling Price");
int SP = sc.nextInt();
System.out.println("Enter Profit");
Double Profit = SP - CP;
Double Percentage = (Profit/CP)*100;
System.out.println("Calculate Profit Percentage "+Percentage);
}
}