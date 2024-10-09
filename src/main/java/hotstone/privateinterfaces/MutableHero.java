package hotstone.privateinterfaces;

import hotstone.standard.StandardHero.powerAbilityActivation;

public interface MutableHero {

void adjustHealth(int value);

void setMana(int value);

void spendMana(int value);

void setPowerAbility(powerAbilityActivation AbilityStatus);

}
