import java.util.Scanner;

public class main2{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input string
        System.out.println("Enter a string:");
        String s = sc.nextLine();

        // i) Change case
        System.out.println("Case changed: " + swapCase(s));

        // ii) Reverse
        String rev = new StringBuilder(s).reverse().toString();
        System.out.println("Reversed string: " + rev);

        // iii) Compare two strings
        System.out.println("Enter second string for comparison:");
        String s2 = sc.nextLine();

        if (s.equals(s2))
            System.out.println("Strings are equal");
        else
            System.out.println("Strings are not equal");

        // iv) Insert one string into another
        String inserted = s.substring(0, s.length()/2) + s2 + s.substring(s.length()/2);
        System.out.println("After inserting second string: " + inserted);

        // v) Upper & lower case
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Lowercase: " + s.toLowerCase());

        // vi) Character present & position
        System.out.println("Enter character to search:");
        char ch = sc.next().charAt(0);

        int pos = s.indexOf(ch);
        if (pos >= 0)
            System.out.println("Character found at position: " + pos);
        else
            System.out.println("Character not found");

        sc.nextLine(); // clear buffer

        // vii) Palindrome check
        if (s.equalsIgnoreCase(rev))
            System.out.println("String is palindrome");
        else
            System.out.println("String is not palindrome");

        // viii) Count words, vowels, consonants
        int words = s.trim().split("\\s+").length;
        int vowels = 0, consonants = 0;

        for (char c : s.toLowerCase().toCharArray()) {
            if (Character.isLetter(c)) {
                if ("aeiou".indexOf(c) >= 0)
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("Words: " + words);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }

    // helper method to swap case
    static String swapCase(String str) {
        StringBuilder sb = new StringBuilder();

        for (char c : str.toCharArray()) {
            if (Character.isUpperCase(c))
                sb.append(Character.toLowerCase(c));
            else if (Character.isLowerCase(c))
                sb.append(Character.toUpperCase(c));
            else
                sb.append(c);
        }

        return sb.toString();
    }
}
