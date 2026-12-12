import java.util.ArrayList;

public abstract class Player {
    ArrayList<Card> cards = new ArrayList<>();
    private final String name;

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Card takeCard() {
        Card card = cards.getFirst();
        cards.removeFirst();
        return card;
    }

    public Card peekCard() {
        return cards.getFirst();
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public void addCard(ArrayList<Card> cardList) {
        cards.addAll(cardList);
    }

    public int getCardCount() {
        return cards.size();
    }

    public abstract int getStatChoice();

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < cards.toArray().length; i++) {
            str.append(cards.get(i).toString());
        }
        return str.toString();
    }
}
