import java.util.Scanner;
class Students{
public static void main(String []args){
Scanner sc = new Scanner (System.in);
System.out.println("enter numbers of pen");
int a = sc.nextInt();
System.out.println("enter numbers of students");
int b = sc.nextInt();
int q=a/b;
int r=a%b;
System.out.println("Quotient"+q);
System.out.println("Remainder"+r);
}
}


