import java.util.*;
public class countnums {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter a number");
        long n=sc.nextLong();
        System.out.println("enter the no u want to know the occurence ");
        int b=sc.nextInt();
        int flag=0;
        while (n!=0) {
            long a =n%10;
            if (a==b) {
                flag+=1;
            }
            n=n/10;
        }
        System.out.println(flag);
        sc.close();
    }
}
