import java.util.*;
public class casecheck {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("enter a word to know if i is in lowercase or uppercase");
        char ch=in.next().trim().charAt(0);
        if (ch >= 'a' && ch <='z') {
            System.out.println("lowercase");
        }
        else{
            System.out.println("uppercase");
        }
        System.out.println(ch);
        in.close();
    }
}
