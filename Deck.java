public class Deck {
    private Card[] cards;

    public Deck(int n) {
        this.cards = new Card[n];
    }
    public Deck() {
        this.cards = new Card[52];
        int index = 0;
        for (int suit = 0; suit <= 3; suit++) {
            for (int rank = 1; rank <= 13; rank++) {
                this.cards[index] = new Card(rank, suit);
                index++;
            }
        }
    }
    public void print() {
        for (Card card : this.cards) {
            System.out.println(card);
        }
    }
    public Card[] getCards() {
        return this.cards;
    }
    public void shuffle() {
        for (int i = 0; i < cards.length; i++) {
            int j = randomInt(i, cards.length - 1);
            swapCards(i, j);
        }
    }
    private static int randomInt(int low, int high) {
        return low + (int) (Math.random() * (high - low + 1));
    }
    public void selectionSort() {
        for (int i = 0; i < cards.length; i++) {
            int lowest = indexLowest(i, cards.length - 1);
            swapCards(i, lowest);
        }
    }
    private int indexLowest(int low, int high) {
        int lowest = low;
        for (int i = low + 1; i <= high; i++) {
            if (cards[i].compareTo(cards[lowest]) < 0) {
                lowest = i;
            }
        }
        return lowest;
    }
    public Deck subdeck(int low, int high) {
    Deck sub = new Deck(high - low + 1);
    for (int i = 0; i < sub.cards.length; i++) {
        sub.cards[i] = this.cards[low + i];
    }
    return sub;
}
    private void swapCards(int i, int j) {
        Card temp = cards[i];
        cards[i] = cards[j];
        cards[j] = temp;
    }
    public static void main(String[] args){
        Deck deck = new Deck();
        deck.shuffle();
        deck.print();
        deck.selectionSort();
        deck.print();
    }
}
