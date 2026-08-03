import java.util.Scanner;
class Multiple_operators
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a");
        int a=sc.nextInt();
        System.out.println("Enter the value of b");
        int b=sc.nextInt();
        System.out.println("Enter the value of c");
        int c=sc.nextInt();
        System.out.println("Enter the value of d");
        int d=sc.nextInt();
        int e=-a+b*c-d;
        System.out.println("E : "+e);
        int x=a+b%c-d;
        System.out.println("X="+x);
        int y=(a+b)%c/d;
        System.out.println("Y="+y);
        int z=-a*b%-c/d;
        System.out.println("Z="+z);
    }
}