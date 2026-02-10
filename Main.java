import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);


    }

    public static void shuffleDeck(Deck flashcards) {
        for (int i = 0; i < 200; i++) {
            int cardsOut = (int) ((Math.random() * flashcards.getSize() * 0.5) + 1);
            int position = (int) ((Math.random() * (flashcards.getSize() - cardsOut)) + 1);

            for (int j = 0; j < cardsOut; j++) {
                Flashcard temp = flashcards.getFlashcard(position);
                flashcards.removeFlashcard(position);
                flashcards.addFlashcard(0, temp);
            }
        }
    }
}
