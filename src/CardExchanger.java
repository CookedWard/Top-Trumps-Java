import java.util.ArrayList;

public class CardExchanger {
    ArrayList<Card> cardPile = new ArrayList<>();

    public int getWinningPlayer(Player[] players, int category) {
        int maxIndex = 0;
        int maxValue = 0;

        for (int i = 0; i < players.length; i++) {
            if (players[i].getCardCount() > 0) {
                int value = players[i].peekCard().getStat(category);
                if (value == maxValue) {
                    maxIndex = -1;
                } else if (value > maxValue) {
                    maxValue = value;
                    maxIndex = i;
                }

                System.out.println("- " + players[i].getName() + " scored " + value);
            }
        }
        if (maxIndex == -1) {
            System.out.println("Tie! Cards added to centre pile");
        } else {
            System.out.println(players[maxIndex].getName() + " wins!");
        }

        return maxIndex;
    }

    public void takeCards(Player[] players) {
        for (Player player : players) {
            if (player.getCardCount() > 0) {
                cardPile.add(player.takeCard());
            }
        }
    }

    public void giveCards(Player[] players, int playerId) {
        players[playerId].addCard(cardPile);
        cardPile.clear();

        for (Player player : players) {
            System.out.println("     " + player.getName() + " has " + player.getCardCount() + " cards");
        }
    }
}
