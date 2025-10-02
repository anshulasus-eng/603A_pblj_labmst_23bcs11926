import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        String s = sc.nextLine();
        
        int vowels = 0, consonants = 0, digits = 0, special = 0;
        String vowelChars = "aeiouAEIOU";
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if (Character.isLetter(ch)) { 
                if (vowelChars.indexOf(ch) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(ch)) { 
                digits++;
            } else { 
                special++;
            }
        }
        
        
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Special Characters: " + special);
        
        sc.close();
    }
}