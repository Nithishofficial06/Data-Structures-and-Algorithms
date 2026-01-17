import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String input = sc.nextLine();
        
        char result = findFirstUnique(input);
        
        if (result != '$') {
            System.out.println("First non-repeating character: " + result);
        } else {
            System.out.println("No non-repeating character found.");
        }
        sc.close();
    }

    public static char findFirstUnique(String s) {
        int[] freq = new int[256];
        
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                return s.charAt(i);
            }
        }
        return '$';
    }
}
