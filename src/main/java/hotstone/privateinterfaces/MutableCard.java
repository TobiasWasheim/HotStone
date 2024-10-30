package hotstone.privateinterfaces;

import hotstone.framework.Card;

public interface MutableCard extends Card {

void adjustHealth(int value);

void adjustAttack(int value);

void activate();

void inactive();

void executeEffect();
}
