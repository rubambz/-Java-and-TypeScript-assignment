import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Card> cards = Arrays.asList(
                new Card(false),
                new Card(true),
                new Card(false),
                new Card(true)
        );

        CardOrganizer sorter = new RecentMistakesFirstSorter();
        List<Card> result = sorter.organize(cards);

        for (Card c : result) {
            System.out.println(c.wasAnsweredIncorrectlyLastRound());
        }
    }
}

