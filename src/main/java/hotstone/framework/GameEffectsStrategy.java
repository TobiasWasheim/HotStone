package hotstone.framework;

public interface GameEffectsStrategy {

    void adjustMinionAttack(Card card, int amount);

    void adjustMinionHealth(Card card, int amount);

    void adjustHeroHealth(Player who, int amount);

    void drawCards(Player who, int amount);

    void destroyMinion(Card card);

    void summonMinion(Player who, String cardName, int mana, int attack, int health, Player owner, String description);
}
