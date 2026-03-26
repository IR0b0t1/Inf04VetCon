import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Podaj tekst");
        Scanner sc = new Scanner(System.in);
        String textInput = sc.nextLine();
        System.out.println("Liczba samogłosek: " + countLetters(textInput));
        System.out.println("Bez powtórzeń: " + removeDuplicates(textInput));
    }

    static int countLetters(String text) {
        int count = 0;
        List<Character> letters = new ArrayList<>() {
            {
                add('a');
                add('ą');
                add('e');
                add('ę');
                add('i');
                add('o');
                add('u');
                add('ó');
                add('y');
                add('A');
                add('Ą');
                add('E');
                add('Ę');
                add('I');
                add('O');
                add('U');
                add('Ó');
                add('Y');
            }
        };

        if (!text.isBlank()) {
            for (int i = 0; i < text.length(); i++) {
                if (letters.contains(text.charAt(i))) {
                    count++;
                }
            }
        }
        return count;
    }

    static String removeDuplicates(String text) {
        if (text.isBlank()) {
            return "";
        }

        StringBuilder textNew = new StringBuilder();
        textNew.append(text.charAt(0));

        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) != text.charAt(i - 1)) {
                textNew.append(text.charAt(i));
            }
        }

        return textNew.toString();
    }
}