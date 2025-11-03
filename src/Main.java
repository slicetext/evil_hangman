import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        WordList wordList = new WordList();

        int length;
        while(true) {
            System.out.print("Word Length: ");
            length = Integer.parseInt(scanner.nextLine());
            if(wordList.isValidLength(length)) {
                break;
            } else {
                System.out.println("Invalid word length. Try again.");
            }
        }

        int guesses = 6;
        while(true) {
            System.out.print("Guess a letter: ");
            String letter = scanner.nextLine();
            var best = wordList.bestWordFamily(letter);
            System.out.println(best);
            if(best.indexOf('.') == -1 && !best.equals("BAD LETTER")) {
                System.out.println("You win winner");
                break;
            }
            if(guesses == 0) {
                System.out.println("You lost loser");
                break;
            }
            guesses--;
        }
    }
}
