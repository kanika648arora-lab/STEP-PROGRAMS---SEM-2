import java.util.Scanner;

public class DeckOfCardsDistributor {

    // Method to initialize a standard 52-card deck
    public static String[] initializeDeck(String[] suits, String[] ranks) {
        int numOfCards = suits.length * ranks.length;
        String[] deck = new String[numOfCards];
        int index = 0;

        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = rank + " of " + suit;
            }
        }
        return deck;
    }

    // Method to shuffle the deck using Fisher-Yates style random swaps
    public static String[] shuffleDeck(String[] deck) {
        int n = deck.length;
        for (int i = 0; i < n; i++) {
            int randomCardNumber = i + (int) (Math.random() * (n - i));
            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }
        return deck;
    }

    // Method to distribute n cards evenly among x players
    public static String[][] distributeCards(String[] deck, int numCardsToDistribute, int numPlayers) {
        if (numPlayers <= 0 || numCardsToDistribute > deck.length || numCardsToDistribute % numPlayers != 0) {
            return null;
        }

        int cardsPerPlayer = numCardsToDistribute / numPlayers;
        String[][] playersHands = new String[numPlayers][cardsPerPlayer];
        int cardIndex = 0;

        for (int card = 0; card < cardsPerPlayer; card++) {
            for (int player = 0; player < numPlayers; player++) {
                playersHands[player][card] = deck[cardIndex++];
            }
        }
        return playersHands;
    }

    // Method to print each player's distributed hand
    public static void printPlayersCards(String[][] playersHands) {
        if (playersHands == null) {
            System.out.println("Cards cannot be evenly distributed with the given parameters.");
            return;
        }

        for (int i = 0; i < playersHands.length; i++) {
            System.out.println("\nPlayer " + (i + 1) + " cards:");
            for (int j = 0; j < playersHands[i].length; j++) {
                System.out.println("  - " + playersHands[i][j]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};

        String[] deck = initializeDeck(suits, ranks);
        deck = shuffleDeck(deck);

        try {
            System.out.print("Enter total number of cards to distribute (max " + deck.length + "): ");
            int n = scanner.nextInt();
            System.out.print("Enter number of players: ");
            int x = scanner.nextInt();

            String[][] distributed = distributeCards(deck, n, x);
            printPlayersCards(distributed);
        } catch (Exception e) {
            System.err.println("Invalid input provided.");
        } finally {
            scanner.close();
        }
    }
}