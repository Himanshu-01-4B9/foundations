import java.util.Scanner;
public class racketsuggester {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Style: 1. ATTACKER | 2. DEFENSIVE | 3. All-Around");
        int style = sc.nextInt();
        System.out.println("Budget: 1. Beginner | 2. Intermediate | 3. Pro");
        int budget = sc.nextInt();
        if (style==1) {
            if (budget==1) {
                System.out.println("Yonex Astrox 01 - Power for beginners.");
            }else if (budget == 2) {
                System.out.println("Yonex Astrox 77 Play - Great smash potential.");
            } else {
                System.out.println("Yonex Astrox 100ZZ - The ultimate power weapon.");
            }
        } 
        
        // --- SPEED BRANCH ---
        else if (style == 2) {
            if (budget == 1) {
                System.out.println("Yonex Nanoflare 001 - Lightweight and easy.");
            } else if (budget == 2) {
                System.out.println("Victor JetSpeed S 12 II - Fast for doubles.");
            } else {
                System.out.println("Yonex Nanoflare 1000Z - World record shuttle speeds.");
            }
        } 
        
        // --- ALL-AROUND BRANCH ---
        else if (style == 3) {
            if (budget == 1) {
                System.out.println("Senston N80 - Affordable carbon fiber.");
            } else if (budget == 2) {
                System.out.println("Yonex Arcsaber 11 Play - Precision control.");
            } else {
                System.out.println("Yonex Arcsaber 11 Pro - The pro's choice for accuracy.");
            }
        } 
        
        // --- INVALID INPUT ---
        else {
            System.out.println("Invalid style selection.");
        }

        sc.close();
    }
}
            
        
    

