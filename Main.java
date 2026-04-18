import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
    //Swap
//    int x=120;
//    int y =389;
//    int temp ;
//    temp = x ;
//    x= y;
//    y=temp;
//    System.out.println("x="+x);
//    System.out.println("y="+y);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number a:");
        int a = sc.nextInt();
        System.out.println("Enter number b:");
        int b = sc.nextInt();
        System.out.println("The addition of 2 two nos is:"+ (a+b));
        System.out.println("The subtraction of 2 nos is:"+ (a-b));
        System.out.println("The multiplocation of the 2 nos is:"+ (a*b));
        System.out.println("The division of the 2 nos is:"+(a/b));
        System.out.println("The Mod of 2 nos is:"+(a%b));
        sc.close();
    }
}