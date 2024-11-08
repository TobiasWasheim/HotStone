package hotstone.variants.EffectStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.framework.EffectStrategy.PlayerTarget;
import hotstone.privateinterfaces.MutableGame;
import hotstone.wizardHub.hotWizardAdapter;
import wizardhub.EffectWizard;
import wizardhub.HotStoneGameTarget;

public class AdjustHeroHealthEffectStrategy implements EffectStrategy {

    private MutableGame game;
    private int value;
    private PlayerTarget playerTarget;


    public AdjustHeroHealthEffectStrategy(MutableGame game, PlayerTarget playerTarget, int value) {
        this.game = game;
        this.value = value;
        this.playerTarget = playerTarget;
    }

    @Override
    public void executeEffect() {
        HotStoneGameTarget gameTarget = new hotWizardAdapter(game);
        EffectWizard EW = new EffectWizard(gameTarget);
        if (playerTarget == PlayerTarget.SELF){
            EW.forMe().forHero().doChangeHealthOrRemove(value);
        }
        else if (playerTarget == PlayerTarget.OPPONENT){
            EW.forOpponent().forHero().doChangeHealthOrRemove(value);
        }
    }
}
