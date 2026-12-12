import java.util.Scanner;

public class HumanPlayer extends Player{
    private final Scanner scanner;

    public HumanPlayer(String name, Scanner scanner) {
        super(name);
        this.scanner = scanner;
    }

    public int getStatChoice() {
        Card topCard = peekCard();

        String[] categoryNames = {"Release Year", "Units Sold", "Launch Price", "Max Resolution", "Game Count"};

        System.out.println(getName() + "'s turn");
        System.out.println(topCard.name());
        System.out.println("0: Release Year     |   " + topCard.getStat(0));
        System.out.println("1: Units Sold       |   " + topCard.getStat(1));
        System.out.println("2: Launch Price     |   " + topCard.getStat(2));
        System.out.println("3: Max Resolution   |   " + topCard.getStat(3));
        System.out.println("4: Game Count       |   " + topCard.getStat(4));

        int playerChoice;
        do {
            System.out.print("(0-4)   ");
            playerChoice = Integer.parseInt(scanner.nextLine().trim());
        }
        while (playerChoice < 0 || playerChoice > 4);

        System.out.println(getName() + " chose " + categoryNames[playerChoice] + "\n");

        return playerChoice;
    }
}
