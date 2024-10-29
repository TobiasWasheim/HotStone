package hotstone.privateinterfaces;

import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Player;

public interface MutableGame extends Game {

void adjustHeroHealth(Player who, int amount);

void adjustCardHealth(Card card, int amount);

void adjustCardAttack(Card card, int amount);

// helper methods

void adjustHealthOf(Card card, int amount);

void deactivateCard(Card card);

void removeCardFromFieldIfDead(Card card);

void activateCardsInFieldFor(Player who);

void drawCardFor(Player who);

void increaseTurnNumberBy(int value);

void resetHeroPowerFor(Player who);

void resetManaFor(Player who);

void removeCardFromHand(Player who, Card card);

void changeAvailableManaFor(Player who, Card card);

void addCardToField(Player who, Card card, int index);

}
