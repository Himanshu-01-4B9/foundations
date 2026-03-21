import java.util.*;

      public class loops {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        //syntax of for loop 
        /*for(initialization;condition;incremen or decrement)
        {
        body;
        }
         */


      //Q1:print numbers 1 to 20
    for (int i = 1; i <=20; i++) {
       System.out.println(i);    
    } 




     //print numbers 1 to n
     System.out.println("enter your name ");
     String name =sc.next();

     System.out.println("enter the no u want to print");
     int n=sc.nextInt();

     for (int i = 1; i <n; i++) {
     System.out.println("radhe radhe : " + name );
        }



     //while loop
     //syntax:
    //  while (condition) {
        //body
    ////  }
  



    int num=1;  //iniialization
    while (num!=5) {  //condition checking
        System.out.println("*");
        num++;  //updation or increment or decrement
        }



    // do while 
    /*
    do {
    }
    while(condition); */



    
    int a=1;
     do
     {
     System.out.println(a);
     a++;
     }while(n<0);

        sc.close();
    }
}
