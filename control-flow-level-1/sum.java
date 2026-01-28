import java.util.Scanner;
class sum{
public static void main(String []args){
Scanner sc = new Scanner(System.in);
System.out.println("enter numbers");
int a = sc.nextInt();
if(a>=0){
System.out.println("natural number");
}
else{
System.out.println("not natural number");
}
double sum = a*(a+1)/2;
System.out.println("Sum of natural no."+sum);
}
}