import java.util.Scanner;
class university{
public static void main(String []args){
Scanner sc = new Scanner(System.in);
System.out.println("enter fee");
int fee = sc.nextInt();
int d = sc.nextInt();
System.out.println("enter discount in percentage");
double a = (fee*d)/100;
double f = fee - d;
System.out.println("total fee after discount"+f);
}
}	


