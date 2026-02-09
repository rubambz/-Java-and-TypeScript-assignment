import { newRecentMistakesFirstSorter } from "./newRecentMistakesFirstSorter";
import { Card } from "./Card";

const cards: Card[] = [
  { wasAnsweredIncorrectlyLastRound: false },
  { wasAnsweredIncorrectlyLastRound: true },
  { wasAnsweredIncorrectlyLastRound: false },
  { wasAnsweredIncorrectlyLastRound: true }
];

const sorter = new newRecentMistakesFirstSorter();
const result = sorter.organize(cards);

console.log(result);
