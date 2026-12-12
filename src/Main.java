import java.util.Scanner;

public class Main {
    static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        // Create all players
        System.out.println("How many human players? ");
        int humanCount = Integer.parseInt(scanner.nextLine().trim());
        System.out.println("How many computer players? ");
        int computerCount = Integer.parseInt(scanner.nextLine().trim());
        int playerCount = humanCount + computerCount;

        Player[] players = new Player[playerCount];

        for (int i = 0; i < humanCount; i++) {
            System.out.println("Enter name for human player " + (i+1));
            players[i] = new HumanPlayer(scanner.nextLine().strip(), scanner);
        }
        for (int i = 0; i < computerCount; i++) {
            players[humanCount+i] = new ComputerPlayer("AI " + (i+1));
        }
        System.out.println("\n\n\n");

        // Game setup
        Deck deck = new Deck();
        deck.deal(players);

        CardExchanger cardExchanger = new CardExchanger();

        int currentPlayerID = (int)(Math.random()*playerCount);

        // Game loop
        while (true) {
            currentPlayerID = (currentPlayerID+1) % playerCount;
            Player player = players[currentPlayerID];
            if (player.getCardCount() == 0) {
                continue;
            } else if (player.getCardCount() == 30) {
                System.out.println(player.getName() + " has won the game!");
                break;
            }

            int winner = cardExchanger.getWinningPlayer(players, player.getStatChoice());

            cardExchanger.takeCards(players);
            if (winner != -1) {
                cardExchanger.giveCards(players, winner);
            }

            Thread.sleep(250);
            System.out.println("\n-------------------------\n");
        }
    }
}
