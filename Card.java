public class Card {

    private boolean wasAnsweredIncorrectlyLastRound;

    public Card(boolean wasAnsweredIncorrectlyLastRound) {
        this.wasAnsweredIncorrectlyLastRound = wasAnsweredIncorrectlyLastRound;
    }

    public boolean wasAnsweredIncorrectlyLastRound() {
        return wasAnsweredIncorrectlyLastRound;
    }
}

