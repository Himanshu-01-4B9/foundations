
import java.util.*;

public class collegeidprinter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your college name");
        String collegename=sc.nextLine();
        
        System.out.println("enter your fullname ");
        String name=sc.nextLine();

        System.out.println("enter your age");
        int age=sc.nextInt();


        System.out.println("current semester");
        int sem=sc.nextInt();

        

        
        System.out.println("your name is :" + name);
        System.out.println("your age :" + age);
        System.out.println("your semester :" + sem);
        System.out.println("your college name is :" + collegename);
        sc.close();
    }
    
}
