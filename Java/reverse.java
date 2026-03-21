import java.util.*;
public class reverse {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        //1st method
        System.out.println("enter a number");
        int a=sc.nextInt();
        while (a!=0) {
            int b=a%10;
            System.out.print(b);
            a=a/10;
        }
        System.out.println();

        //2nd method

        System.out.println("enter a number to be reversed ");
        int c=sc.nextInt();
        int rev=0;
        while (c!=0) {
            int rem=c%10;
            rev=rev*10+rem;
            c=c/10;
        }
        System.out.println(rev);
        
        sc.close();
    }    
}
