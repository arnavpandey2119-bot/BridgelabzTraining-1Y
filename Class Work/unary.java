import java.util.Scanner;
class unary{
public static void main(String []args){
Scanner sc = new Scanner(System.in);
System.out.println("enter a number");
int a = sc.nextInt();
System.out.println(a++);
System.out.println(++a);
System.out.println(a--);
System.out.println(--a);
}
}



