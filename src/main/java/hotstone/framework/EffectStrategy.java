package hotstone.framework;

public interface EffectStrategy {

    public enum PlayerTarget {SELF, OPPONENT};

    void executeEffect();

}
