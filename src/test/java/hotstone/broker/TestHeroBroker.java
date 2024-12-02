package hotstone.broker;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import frds.broker.ClientRequestHandler;
import frds.broker.Invoker;
import frds.broker.Requestor;
import frds.broker.marshall.json.StandardJSONRequestor;
import hotstone.broker.client.GameClientProxy;
import hotstone.broker.client.HeroClientProxy;
import hotstone.broker.doubles.LocalMethodClientRequestHandler;
import hotstone.broker.doubles.StubGameForBroker;
import hotstone.broker.server.HotStoneGameInvoker;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;

/** Skeleton test case for a 'depth-first' test-driven
 * development process to develop the Broker implementation
 * of client proxies and invokers, for all 'primitive' methods
 * in Game, that is, methods that do NOT take objects as
 * parameters, only primitive types and Strings.
 */
public class TestHeroBroker {
    private Hero heroClientProxy;
    private GameClientProxy gameClientProxy;

    @BeforeEach
    public void setup() {
        // Define servant on server
        Game servant = new StubGameForBroker();

        // Which is used to instanciate the invoker
        Invoker invoker = new HotStoneGameInvoker(servant);

        // Make fake client request handler, used to make the requester
        ClientRequestHandler crh = new LocalMethodClientRequestHandler(invoker);
        Requestor requestor = new StandardJSONRequestor(crh);

        // Now we can make the client proxy
        gameClientProxy = new GameClientProxy(requestor);
        String heroID = gameClientProxy.getHero(Player.FINDUS).getId();
        heroClientProxy = new HeroClientProxy(requestor, heroID);
    }

    @Test
    public void shouldHaveGetMana42() {
        // Given a fake hero stub, which
        // return 42 for getMana()

        // Ask for the mana on the client side
        int mana = heroClientProxy.getMana();

        // Should return 42
        assertThat(mana, is(42));
    }

    @Test
    public void shouldHaveGetHealth137(){
        // Given a fake hero stub, which
        // return 137 for getHealth()

        // Ask for the health on the client side
        int health = heroClientProxy.getHealth();

        // Should return 42
        assertThat(health, is(137));
    }

    @Test
    public void shouldHaveCanUsePowerTrue(){
        // Given a fake hero stub, which
        // return true for canUsePower()

        // Ask for the method on the client side
        boolean usePower = heroClientProxy.canUsePower();

        // Should return true
        assertThat(usePower, is(true));
    }

    @Test
    public void shouldHaveGetTypeHelloWorld() {
        // Given a fake hero stub, which
        // return Hello world for getType()

        // Ask for the method on the client side
        String type = heroClientProxy.getType();

        // Should return hello world
        assertThat(type, is("Hello World"));
    }

    @Test
    public void shouldHaveGetOwnerFindus() {
        // Given a fake hero stub, which
        // return FINDUS for getOwner()

        // Ask for the method on the client side
        Player player = heroClientProxy.getOwner();

        // Should return hello world
        assertThat(player, is(Player.FINDUS));
    }

    @Test
    public void shouldHaveGetEffectDescriptionEntanglement() {
        // Given a fake hero stub, which
        // return Entanglement for getEffectDescription()

        // Ask for the method on the client side
        String description = heroClientProxy.getEffectDescription();

        // Should return hello world
        assertThat(description, is("Entanglement"));
    }

}