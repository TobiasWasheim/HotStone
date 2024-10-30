package hotstone.privateinterfaces;

import hotstone.framework.Hero;
import hotstone.standard.StandardHero.powerAbilityActivation;

public interface MutableHero extends Hero {

void adjustHealth(int value);

void setMana(int value);

void spendMana(int value);

void setPowerAbility(powerAbilityActivation AbilityStatus);

}
