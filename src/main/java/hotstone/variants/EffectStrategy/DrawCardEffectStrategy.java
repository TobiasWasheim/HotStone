package hotstone.variants.EffectStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.privateinterfaces.MutableGame;
import hotstone.wizardHub.hotWizardAdapter;
import wizardhub.EffectWizard;
import wizardhub.HotStoneGameTarget;

public class DrawCardEffectStrategy implements EffectStrategy {

    private MutableGame game;
    private int amount;


    public DrawCardEffectStrategy(MutableGame game, int amount) 
    {
        this.game = game;
        this.amount = amount;
    }

    @Override
    public void executeEffect() {
        HotStoneGameTarget gameTarget = new hotWizardAdapter(game);
        EffectWizard EW = new EffectWizard(gameTarget);
        for (int i = 0; i < amount; i++) {
            EW.forMe().doDrawCard();
        }
    }

}
