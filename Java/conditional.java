
import java.util.*;
public class conditional
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // syntax of if statements:
        // if(boolean expression T or F){
        //     body
        //   }
        // else
        // {
        // body
        // }e
        // System.out.println("enter your salary");
        // int salary=sc.nextInt();
        // if(salary>50000)
        // { System.out.println("you have earned a bonus of 2500");
        //     salary+=5000;
        //     System.out.println("you have earned a bonus of 5000");
        // }
        // else{
        //     salary+=2500;
        //     System.out.println("you have earned a bonus of 2500");
        // }
        // System.out.println("your updated salary is " + salary);
        System.out.println("enter your salary");
        int salary=sc.nextInt();
        if(salary>50000)
        {
            salary+=5000;
            System.out.println("you have earned a bonus of 5000");
        }
        else if(salary<50000 && salary>25000){
            salary+=2500;
            System.out.println("you have earned a bonus of 2500");
        }
        else if(salary<25000 && salary>10000)
        {
            salary+=1000;
             System.out.println("you have earned a bonus of 1000");
        }
        else
        {
            System.out.println("tell your boss to increase your salary No Bonus ");
        }
        System.out.println("your updated salary is " + salary);

        sc.close();

    }
}