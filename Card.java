public class Card {
    private final int rank;
    private final int suit;
    public static final String[] RANKS = {
        null, "Ace", "2", "3", "4", "5", "6", "7",
        "8", "9", "10", "Jack", "Queen", "King"};

    public static final String[] SUITS = {
        "Clubs", "Diamonds", "Hearts", "Spades"};
    public Card(int rank, int suit) {
        this.rank = rank;
        this.suit = suit;
    }
    public int getRank() {
        return this.rank;
    }

    public int getSuit() {
        return this.suit;
    }
    public boolean equals(Card that) {
    return this.rank == that.rank
        && this.suit == that.suit;
    }
    
     public String toString() {
        return RANKS[this.rank] + " of " + SUITS[this.suit];
    }
    public int compareTo(Card that) {
    if (this.suit < that.suit) {
        return -1;
    }
    if (this.suit > that.suit) {
        return 1;
    }
    if (this.rank < that.rank) {
        return -1;
    }
    if (this.rank > that.rank) {
        return 1;
    }
   
    return 0;
    }
    public static void printDeck(Card[] cards) {
    for (Card card : cards) {
        System.out.println(card);
    }
}
public static int search(Card[] cards, Card target) {
    for (int i = 0; i < cards.length; i++) {
        if (cards[i].equals(target)) {
            return i;
        }
    }
    return -1;
}
public static int binarySearch(Card[] cards, Card target) {
    int low = 0;
    int high = cards.length - 1;
    while (low <= high) {
        int mid = (low + high) / 2;                 // step 1
        int comp = cards[mid].compareTo(target);

        if (comp == 0) {                            // step 2
            return mid;
        } else if (comp < 0) {                      // step 3
            low = mid + 1;
        } else {                                    // step 4
            high = mid - 1;
        }
    }
    return -1;
}
    
    public static void main(String[] args){
        // Card card = new Card(3, 1);
        // Card card1 = new Card(2,2);
        // System.out.println(card+ " \n" + card1);
        // System.out.println(card1.equals(card));
        // System.out.println(card.compareTo(card1));
        Card[] cards = new Card[52];
        
        int index = 0;
        for (int suit = 0; suit <= 3; suit++) {
           for (int rank = 1; rank <= 13; rank++) {
                cards[index] = new Card(rank, suit);
                index++;
                }
        }
    Card card = new Card(11, 0);
    System.out.println(Card.binarySearch(cards, card));
       
        
    }
    
}
