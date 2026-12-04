import java.util.Scanner;

public class Day03Dinner1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String sentence = input.nextLine();

        String[] words = sentence.split("\\s+");

        int count = 0;

        for (int index = 0; index < words.length; index++) {

            if (words[index].length() > 5) {
                count++;
            }
        }

        System.out.println("Words longer than 5 letters: " + count);


    }
}
