import java.util.*;

public class Deck {
    private Card[] cards;

    private void initCards() {
        cards = new Card[30];

        // Stats: {Release Year, Units Sold (M), Launch Price ($), Max Res (p), Approx. Games}
        cards[0]  = new Card("Atari 2600", new int[]{1977, 30, 199, 192, 500});
        cards[1]  = new Card("NES", new int[]{1983, 62, 179, 240, 1375});
        cards[2]  = new Card("Sega Master System", new int[]{1985, 13, 200, 192, 340});
        cards[3]  = new Card("Game Boy", new int[]{1989, 119, 89, 144, 1040});
        cards[4]  = new Card("Sega Mega Drive", new int[]{1988, 31, 189, 224, 880});
        cards[5]  = new Card("SNES", new int[]{1990, 49, 199, 224, 1750});
        cards[6]  = new Card("Neo Geo AES", new int[]{1990, 1, 649, 224, 150});
        cards[7]  = new Card("Sega Game Gear", new int[]{1990, 11, 149, 144, 360});
        cards[8]  = new Card("Sega Saturn", new int[]{1994, 9, 399, 480, 1020});
        cards[9]  = new Card("PlayStation 1", new int[]{1994, 102, 299, 480, 4100});
        cards[10] = new Card("Nintendo 64", new int[]{1996, 33, 199, 480, 390});
        cards[11] = new Card("Game Boy Color", new int[]{1998, 49, 79, 144, 915});
        cards[12] = new Card("Sega Dreamcast", new int[]{1998, 9, 199, 480, 620});
        cards[13] = new Card("PlayStation 2", new int[]{2000, 160, 299, 1080, 4300});
        cards[14] = new Card("Game Boy Advance", new int[]{2001, 82, 99, 160, 1530});
        cards[15] = new Card("Nintendo GameCube", new int[]{2001, 22, 199, 480, 650});
        cards[16] = new Card("Original Xbox", new int[]{2001, 24, 299, 1080, 990});
        cards[17] = new Card("Nintendo DS", new int[]{2004, 154, 149, 192, 3400});
        cards[18] = new Card("PlayStation Portable", new int[]{2004, 80, 249, 272, 1370});
        cards[19] = new Card("Xbox 360", new int[]{2005, 84, 399, 1080, 2150});
        cards[20] = new Card("PlayStation 3", new int[]{2006, 87, 599, 1080, 2500});
        cards[21] = new Card("Nintendo Wii", new int[]{2006, 102, 249, 480, 1600});
        cards[22] = new Card("Nintendo 3DS", new int[]{2011, 76, 249, 240, 1380});
        cards[23] = new Card("PlayStation Vita", new int[]{2011, 16, 249, 544, 1550});
        cards[24] = new Card("Wii U", new int[]{2012, 14, 349, 1080, 780});
        cards[25] = new Card("PlayStation 4", new int[]{2013, 117, 399, 2160, 3400});
        cards[26] = new Card("Xbox One", new int[]{2013, 58, 499, 2160, 2900});
        cards[27] = new Card("Nintendo Switch", new int[]{2017, 157, 299, 1080, 5000});
        cards[28] = new Card("PlayStation 5", new int[]{2020, 100, 499, 2160, 1100});
        cards[29] = new Card("Nintendo Switch 2", new int[]{2025, 26, 449, 2160, 250});
    }

    public Deck() {
        initCards();
    }

    public void deal(Player[] playerHands) {
        List<Card> cardList = Arrays.asList(cards);
        Collections.shuffle(cardList);
        cards = cardList.toArray(new Card[0]);
        for (int i = 0; i < cards.length; i++) {
            playerHands[i % playerHands.length].addCard(cards[i]);
        }
    }


}
