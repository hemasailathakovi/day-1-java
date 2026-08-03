import java.util.Scanner;
class Num_digits
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a=sc.nextInt();
        if(a<=9 && a>=0)
        {
            System.out.print("Number of digits is 1");
        }
        else if(a<=99 && a>=10)
        {
            System.out.print("Number of digits is 2");
        }
        else if(a<=999 && a>=100)
        {
            System.out.print("Number of digits is 3");
        }
        else if(a<=9999 && a>=1000)
        {
            System.out.print("Number of digits is 4");
        }
        else if(a<=99999 && a>=10000)
        {
            System.out.print("Number of digits is 5");
        }
        else if(a<=999999 && a>=100000)
        {
            System.out.print("Number of digits is 6");
        }
        else if(a<=9999999 && a>=1000000)
        {
            System.out.print("Number of digits is 7");
        }
        else
        {
            System.out.print("Out of range");
        }
    }
}