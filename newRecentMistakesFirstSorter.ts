import { CardOrganizer } from "./CardOrganizer";
import { Card } from "./Card";

export class newRecentMistakesFirstSorter implements CardOrganizer {

  organize(cards: Card[]): Card[] {
    const wrongLastRound: Card[] = [];
    const correctLastRound: Card[] = [];

    for (const card of cards) {
      if (card.wasAnsweredIncorrectlyLastRound) {
        wrongLastRound.push(card);
      } else {
        correctLastRound.push(card);
      }
    }

    return wrongLastRound.concat(correctLastRound);
  }
}
