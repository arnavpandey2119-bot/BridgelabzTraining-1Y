import java.util.Scanner;
class smaller{
public static void main(String []args){
Scanner sc = new Scanner(System.in);
System.out.println("enter numbers");
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();
if(a<b&&b<c){
System.out.println("a is smaller ");
}
else if(b<c&&c<a){
System.out.println("b is smaller");
}
else{
System.out.println("c is smaller ");
}
}
}