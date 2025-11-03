import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordList {
    ArrayList<String> words = new ArrayList<>(127143);
    HashMap<Integer, Integer> lengths = new HashMap<>();
    int length;

    HashMap<Integer, String> category= new HashMap<>();

    public WordList() throws IOException {
        File file = new File("src/dictionary.txt");
        Scanner scanner = new Scanner(file);
        while (scanner.hasNextLine()) {
            String word = scanner.nextLine();
            int wordLength = word.length();
            // Initialize
            if(!lengths.containsKey(wordLength)) {
                lengths.put(wordLength, 0);
            }
            lengths.put(wordLength, lengths.get(wordLength) + 1);
            words.add(word);
        }
    }

    public boolean isValidLength(int length) {
        if(lengths.containsKey(length) && lengths.get(length) > 10) {
            this.length = length;
            return true;
        } else {
            return false;
        }
    }

    public int regexMatches(String regex) {
        int count = 0;
        for(String word : words) {
            if(word.matches(regex) && word.length() == length) {
                count++;
            }
        }
        return count;
    }

    private String joinRegex(String[] regex) {
        String result = "";
        for(String s : regex) {
            if(s == null) {
                result += ".";
            } else {
                result += s;
            }
        }
        return result;
    }

    public ArrayList<RegexOption> genRegex(String letter) {
        String[] word = new String[length];
        ArrayList<RegexOption> options = new ArrayList<>();

        // Load known letters
        for(Map.Entry<Integer, String> e : category.entrySet()) {
            word[e.getKey()] = e.getValue();
        }

        // Gen all possibilities
//        options.add(new RegexOption(joinRegex(word), "", -1));
        for(int i = 0; i < length; i++) {
            if(category.get(i) == null) {
                String[] temp = word.clone();
                temp[i] = letter;

                String regex = joinRegex(temp);

                options.add(new RegexOption(regex, letter, i));
            }
        }

        return options;
    }

    // User Facing
    public String bestWordFamily(String letter) {
        var options = genRegex(letter);

        RegexOption best = options.getFirst();
        int bestNum = -1;

        for(RegexOption option : options) {
            int matches = regexMatches(option.regex);
            if(matches > bestNum) {
                best = option;
                bestNum = matches;
            }
        }

        if(bestNum == 0) {
            return "BAD LETTER";
        }

        if(best.newLetterIndex >= 0) {
            category.put(best.newLetterIndex, best.newLetter);
        }

        return best.regex;
    }
}
