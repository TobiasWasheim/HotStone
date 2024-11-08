package hotstone.variants.EffectStrategy;

import hotstone.framework.EffectStrategy;
import hotstone.framework.IndexStrategy;
import hotstone.framework.Player;
import hotstone.privateinterfaces.MutableGame;
import hotstone.wizardHub.hotWizardAdapter;
import wizardhub.EffectWizard;
import wizardhub.HotStoneGameTarget;

public class AdjustMinionHealthEffectStrategy implements EffectStrategy{

    private MutableGame game;
    private int value;
    private PlayerTarget playerTarget;
    private IndexStrategy indexStrategy;


    public AdjustMinionHealthEffectStrategy(MutableGame game, PlayerTarget playerTarget, 
                                            int value, IndexStrategy indexStrategy) 
    {
        this.game = game;
        this.value = value;
        this.playerTarget = playerTarget;
        this.indexStrategy = indexStrategy;
    }

    @Override
    public void executeEffect() {
        Player player = game.getPlayerInTurn();
        HotStoneGameTarget gameTarget = new hotWizardAdapter(game);
        EffectWizard EW = new EffectWizard(gameTarget);

        if (playerTarget == PlayerTarget.SELF) {
            Player who = player;
            int index = indexStrategy.getIndex(game.getFieldSize(who));
            EW.forMe().forMinionAt(index).doChangeHealthOrRemove(value);

        } else if (playerTarget == PlayerTarget.OPPONENT) {
            Player who = Player.computeOpponent(player);
            int index = indexStrategy.getIndex(game.getFieldSize(who));
            EW.forOpponent().forMinionAt(index).doChangeHealthOrRemove(value);
        } 
        
    }

}
