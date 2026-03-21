import java.util.*;
public class Fibonacci {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int p=0;
        int i=1;
        System.out.println("enter the number till when u want to display fibonacci series ");
        int n=in.nextInt();
        int count=2;
        while(count<=n){
            int temp=i;
            i=i+p;
            p=temp;
            count++;
        }
        System.out.println(i);
        in.close();
    }    
}
