public class ComputerPlayer extends Player{
    public ComputerPlayer(String name) {
        super(name);
    }

    public int getStatChoice() {
        Card topCard = peekCard();

        String[] categoryNames = {"Release Year", "Units Sold", "Launch Price", "Max Resolution", "Game Count"};

        float[] minValues = {1977, 1, 79, 144, 150};
        float[] maxValues = {2025, 160, 649, 2160, 5000};
        int bestIndex = 0;
        float bestValue = 0;

        for (int i = 0; i < 5; i++) {
            float value = (topCard.getStat(i) - minValues[i]) / (maxValues[i] - minValues[i]);
            if (value > bestValue) {
                bestValue = value;
                bestIndex = i;
            }
        }

        System.out.println(getName() + "'s turn");
        System.out.println(topCard.name());
        System.out.println("   Release Year     |   " + topCard.getStat(0));
        System.out.println("   Units Sold       |   " + topCard.getStat(1));
        System.out.println("   Launch Price     |   " + topCard.getStat(2));
        System.out.println("   Max Resolution   |   " + topCard.getStat(3));
        System.out.println("   Game Count       |   " + topCard.getStat(4));

        System.out.println(getName() + " chose " + categoryNames[bestIndex] + "\n");

        return bestIndex;
    }

}
