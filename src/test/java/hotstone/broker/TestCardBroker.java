package hotstone.broker;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import frds.broker.ClientRequestHandler;
import frds.broker.Invoker;
import frds.broker.Requestor;
import frds.broker.marshall.json.StandardJSONRequestor;
import hotstone.broker.client.CardClientProxy;
import hotstone.broker.client.GameClientProxy;
import hotstone.broker.doubles.LocalMethodClientRequestHandler;
import hotstone.broker.doubles.StubGameForBroker;
import hotstone.broker.server.HotStoneGameInvoker;
import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Player;

/** Skeleton test case for a 'depth-first' test-driven
 * development process to develop the Broker implementation
 * of client proxies and invokers, for all 'primitive' methods
 * in Game, that is, methods that do NOT take objects as
 * parameters, only primitive types and Strings.
 */
public class TestCardBroker {
    private Card cardClientProxy;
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
        String cardID = gameClientProxy.getCardInHand(Player.FINDUS, 0).getId();
        cardClientProxy = new CardClientProxy(requestor, cardID);
    }

    @Test
    public void shouldGetNameAlice() {
    // Given a stub game which is hard coded to
    // return getName() "Alice"

    // Ask for the name on the client side
    String name = cardClientProxy.getName();

    // assert 
    assertThat(name, is("Alice"));
    }

    @Test
    public void shouldGetManaCost136() {
    // Given a stub game which is hard coded to
    // return getManaCost() 136

    // Ask for the mana cost on the client side
    int manaCost = cardClientProxy.getManaCost();

    // assert 
    assertThat(manaCost, is(136));  
    }

    @Test
    public void shouldGetAttack285() {
    // Given a stub game which is hard coded to
    // return getAttack() 285

    // Ask for the attack on the client side
    int attack = cardClientProxy.getAttack();

    // assert 
    assertThat(attack, is(285));   
    }

    @Test
    public void shouldGetHealth2024() {
    // Given a stub game which is hard coded to
    // return getHealth() 2024

    // Ask for the health on the client side
    int health = cardClientProxy.getHealth();

    // assert 
    assertThat(health, is(2024));  
    }

    @Test
    public void shouldIsActivefalse() {
    // Given a stub game which is hard coded to
    // return isActive() false

    // Ask for the active/inactive boolean on the client side
    boolean active = cardClientProxy.isActive();

    // assert 
    assertThat(active, is(false));  
    }

    @Test
    public void shouldHaveGetOwnerPeddersen() {
    // Given a stub game which is hard coded to
    // return getOwner() Player.PEDDERSEN

    // Ask for the player on the client side
    Player owner = cardClientProxy.getOwner();

    // assert 
    assertThat(owner, is(Player.PEDDERSEN)); 
    }

    @Test
    public void shouldHaveGetEffectDescriptionQuantumTunneling() {
        // Given a fake card stub which is hard coded to
        // return getEffectDescription() "Quantum tunneling"

        // Ask for the method on the client side
        String description = cardClientProxy.getEffectDescription();

        // Should return hello world
        assertThat(description, is("Quantum tunneling"));
    }

    
}