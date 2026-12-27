public class War {
    public static void main(String[] args) {
        // create and shuffle
        Deck deck = new Deck();
        deck.shuffle();

        // divide into two piles
        Pile p1 = new Pile();
        p1.addDeck(deck.subdeck(0, 25));

        Pile p2 = new Pile();
        p2.addDeck(deck.subdeck(26, 51));

        // play the game
        int rounds = 0;

        while (!p1.isEmpty() && !p2.isEmpty() && rounds < 10000) {
            Card c1 = p1.popCard();
            Card c2 = p2.popCard();

            int diff = c1.getRank() - c2.getRank();

            // NEW: randomly choose which card goes back first
            Card first = c1;
            Card second = c2;
            if (Math.random() < 0.5) {
                first = c2;
                second = c1;
            }

            if (diff > 0) {
                p1.addCard(first);
                p1.addCard(second);
            } else if (diff < 0) {
                p2.addCard(first);
                p2.addCard(second);
            } 
            rounds++;
        }

        // display the winner
        if (p2.isEmpty()) {
            System.out.println("Player 1 wins!");
        } else if (p1.isEmpty()) {
            System.out.println("Player 2 wins!");
        } 
    }
}
