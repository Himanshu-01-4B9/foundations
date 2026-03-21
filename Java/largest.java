import java.util.*;
public class largest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        //1st method

        System.out.println("enter 3 no to decide which is the largest");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        //Q: find the largest of the three numbers
        
        if (a>b && a>c) {
            System.out.println("Max:"+a);
            
        } else if (b>a && b>c){
            System.out.println("Max:"+b);
        } 
        else
        {
            System.out.println("Max:"+c);
        }

        // 2nd method

        int max=a;
        if (b>max) {
            max=b;
        } else if(c>max) {
            max=c;            
        }
        else{
            max=a;
        }
        System.out.println("largest no is : " + max);

        //3rd method 

        int decide=Math.max(c,Math.max(a, b));
        System.out.println(decide);
        sc.close();
    }
}
