
import java.util.Random;
import java.util.Scanner;

public class GuessTheWord {
    public static void main(String[] args) {

        System.out.println("******************************");
        System.out.println("Welcome to Guess The Word Game");
        System.out.println("******************************");

        // STEP 01
        // Array of words
        String[] words = {
                "Laptop",  "Jungle", "Recipe", "Avalanche", "Tsunami",
                "Astronomy", "Microscope", "Symphony", "Eclipse", "Galaxy",
                "Rainbow", "Volcano", "Cemetery", "Horizon", "Comet",
                "Tornado", "Octopus", "Avalanche", "Symphony", "Whirlpool"
        };

        // Array of hints
        String[] hints = {
                "Your portable workstation!", "Nature's maze of green.",
                "Cooking's secret code.", "Snow's wild rush.", "Ocean's monstrous wave.",
                "Stargazing science.", "Tiny world explorer.", "Harmonious orchestra magic.",
                "Sun and moon meet.", "Universe's city of stars.", "Nature's vibrant arch.",
                "Earth's fiery fury.", "Resting place of souls.", "Earth's distant line.",
                "Space's icy visitor.", "Sky's furious twister.", "Ocean's eight-armed wonder.",
                "Snow's sudden slide.", "Music's majestic symphony.", "Water's swirling vortex."
        };

        // STEP 02
        // Generate a radom number between 0 and words array length (size of the array)
        Random random = new Random();
        int selectedWordIndex = random.nextInt(words.length);

        String selectedWord = words[selectedWordIndex].toUpperCase();
        String selectedHint = hints[selectedWordIndex];

        // System.out.println(selectedWordIndex);
        // System.out.println(selectedWord);
        // System.out.println(selectedHint);

        // STEP 03
        String incompleteWord = "";
        for (int i = 0; i < selectedWord.length(); i++) {
            if (i == 0 || i == selectedWord.length() - 1) {
                incompleteWord += selectedWord.charAt(i);
            } else {
                incompleteWord += "_";
            }

        }
        // System.out.println(incompleteWord);

        // STEP 04
        // Number of guesses
        int numberOfGuesses = 0;

        System.out.println("Your Word Is:");
        System.out.println(incompleteWord);
        System.out.println("Hint Is: " + selectedHint);

        Scanner input = new Scanner(System.in);

        while (numberOfGuesses < 3) {

            System.out.println("It's Your Chance To Make A Guess - Make a guess");

            String userGuessWord = input.next().toUpperCase();

            System.out.println("Your Guess Is:" + userGuessWord);

            numberOfGuesses = numberOfGuesses + 1;

            if (userGuessWord.equals(selectedWord)) {
                System.out.println("Hooray! You have successfully guessed the word...");

                break;
            } else {
                System.out.println("Oops! Wrong guess, You have " + (3 - numberOfGuesses) + " more guesses left...");
            }

        }
        input.close();
        // System.out.println("Welcome to Guest The Word Game");
    }

}
