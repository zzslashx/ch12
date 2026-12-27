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
   private static Deck merge(Deck d1, Deck d2) {
    // new deck big enough for all the cards
    Deck d3 = new Deck(d1.cards.length + d2.cards.length);

    int i = 0; // position in d1
    int j = 0; // position in d2

    for (int k = 0; k < d3.cards.length; k++) {
        if (i >= d1.cards.length) {
            // d1 is used up, so take from d2
            d3.cards[k] = d2.cards[j];
            j++;
        } else if (j >= d2.cards.length) {
            // d2 is used up, so take from d1
            d3.cards[k] = d1.cards[i];
            i++;
        } else if (d1.cards[i].compareTo(d2.cards[j]) <= 0) {
            // d1 has the lower card (or they're equal)
            d3.cards[k] = d1.cards[i];
            i++;
        } else {
            // d2 has the lower card
            d3.cards[k] = d2.cards[j];
            j++;
        }
    }
    return d3;
}
public Deck almostMergeSort() {
    int mid = this.cards.length / 2;
    // divide the deck into two subdecks
    Deck d1 = this.subdeck(0, mid - 1);
    Deck d2 = this.subdeck(mid, this.cards.length - 1);
    // sort the subdecks using selectionSort
    d1.selectionSort();
    d2.selectionSort();
    // merge the subdecks, return the result
    return merge(d1, d2);
}
public Deck mergeSort() {
    // if the deck has 0 or 1 cards, return it
    if (this.cards.length <= 1) {
        return this;
    }

    // divide the deck into two subdecks
    int mid = this.cards.length / 2;
    Deck d1 = this.subdeck(0, mid - 1);
    Deck d2 = this.subdeck(mid, this.cards.length - 1);

    // sort the subdecks using mergeSort
    d1 = d1.mergeSort();
    d2 = d2.mergeSort();
    // merge the result
    return merge(d1, d2);
}
    public static void main(String[] args){
        Deck deck = new Deck();
     //   deck.shuffle();
      //  deck.print();
      //  deck.selectionSort();
     //  deck.print();
    }
}
