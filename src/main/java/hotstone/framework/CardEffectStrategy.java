package hotstone.framework;

public interface CardEffectStrategy {

void addAttackToMinion(Card card, int amount);

void adjustHeroHealth(Player who, int amount);

void drawCards(Player who, int amount);

void destroyMinion(Card card);

void executeCardEffect(Card card);

}
