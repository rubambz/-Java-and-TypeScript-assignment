import java.util.ArrayList;
import java.util.List;

public class RecentMistakesFirstSorter implements CardOrganizer {

    @Override
    public List<Card> organize(List<Card> cards) {

        List<Card> wrongLastRound = new ArrayList<>();
        List<Card> correctLastRound = new ArrayList<>();

        for (Card card : cards) {
            if (card.wasAnsweredIncorrectlyLastRound()) {
                wrongLastRound.add(card);
            } else {
                correctLastRound.add(card);
            }
        }

        List<Card> result = new ArrayList<>();
        result.addAll(wrongLastRound);
        result.addAll(correctLastRound);

        return result;
    }
}
