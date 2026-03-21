import java.util.*;
public class Calculator {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int ans =0;
        
        while(true){

        System.out.println("enter the operation u want to do +,-,*,/,%");
        char ch=sc.next().trim().charAt(0);

        if (ch=='+' || ch=='-' || ch=='*' || ch=='/' || ch=='%') {

        System.out.println("enter 2 numbers");
        int num1=sc.nextInt();
        int num2=sc.nextInt();

            if (ch=='+') {
                ans=num1+num2;
            }
            if (ch=='-') {
                ans=num1-num2;
            }     
            if (ch=='*') {
                ans=num1*num2;
            } 
            if (ch=='/') {
                ans=num1/num2;
            } 
            if (ch=='%') {
                ans=num1%num2;
            }  

        }
        else if(ch=='x' || ch=='X')
        {
            break;
        }
        else{
            System.out.println("invalid operation performed");
        }
          System.out.println(ans);
        }
        
        sc.close();
     }
}