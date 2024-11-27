/*
 * Copyright (C) 2022 - 2024. Henrik Bærbak Christensen, Aarhus University.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 *
 * You may obtain a copy of the License at
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package hotstone.broker.server;

import java.util.ArrayList;
import java.util.HashMap;

import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;

import frds.broker.Invoker;
import frds.broker.ReplyObject;
import frds.broker.RequestObject;
import hotstone.broker.common.OperationNames;
import hotstone.broker.doubles.StubCardForBroker;
import hotstone.broker.doubles.StubHeroForBroker;
import hotstone.framework.Card;
import hotstone.framework.Game;
import hotstone.framework.Hero;
import hotstone.framework.Player;
import hotstone.framework.Status;

/** TODO: Template code for solving the Broker exercises */
public class HotStoneGameInvoker implements Invoker {

  private final Gson gson;
  private final Game servant;
  private final Hero stubHero;
  private final Card stubCard;

  // Look up maps
  private HashMap<String,Card> cardMap = new HashMap<>();
  private HashMap<String,Hero> heroMap = new HashMap<>();


  public HotStoneGameInvoker(Game servant) {
    gson = new Gson();
    this.servant = servant;

    // Make a fake hero
    this.stubHero = new StubHeroForBroker();

    // Make a fake card
    this.stubCard = new StubCardForBroker();
  }

  private Hero lookUpHero(String objectID) {
    return heroMap.get(objectID);
  }

  private Card lookUpCard(String objectID) {
    return cardMap.get(objectID);
  }

  @Override
  public String handleRequest(String request) {
    
    RequestObject requestObject = gson.fromJson(request, RequestObject.class);
    String objectID = requestObject.getObjectId();

    JsonArray array = JsonParser.parseString(requestObject.getPayload()).getAsJsonArray();
    ReplyObject replyObject;

    try {
        // Game calls
        if (requestObject.getOperationName().equals(OperationNames.GAME_GET_TURN_NUMBER)) {
          int turnNumber = servant.getTurnNumber();
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(turnNumber));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_PLAYER_IN_TURN)) {
          Player playerInTurn = servant.getPlayerInTurn();
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(playerInTurn));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_WINNER)) {
            Player playerWinner = servant.getWinner();
            replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(playerWinner));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_DECK_SIZE)) {
          Player who = gson.fromJson(array.get(0), Player.class);
          int deckSize = servant.getDeckSize(who);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(deckSize));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_HAND_SIZE)) {
          Player who = gson.fromJson(array.get(0), Player.class);
          int handSize = servant.getHandSize(who);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(handSize));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_FIELD_SIZE)) {
          Player who = gson.fromJson(array.get(0), Player.class);
          int fieldSize = servant.getFieldSize(who);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(fieldSize));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_CARD_IN_HAND)) {
          Player who = gson.fromJson(array.get(0), Player.class);
          int index = gson.fromJson(array.get(1), Integer.class);
          Card card = servant.getCardInHand(who, index);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(card.getId()));
          // Add card to card map for later lookup
          cardMap.put(card.getId(), card);
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_CARD_IN_FIELD)) {
          Player who = gson.fromJson(array.get(0), Player.class);
          int index = gson.fromJson(array.get(1), Integer.class);
          Card card = servant.getCardInField(who, index);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(card.getId()));
          // Add card to card map for later lookup
          cardMap.put(card.getId(), card);
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_HERO)) {
          Player who = gson.fromJson(array.get(0), Player.class);
          Hero hero = servant.getHero(who);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(hero.getId()));
          // Add hero to hero map for later lookup
          heroMap.put(hero.getId(), hero);
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_HAND)) {
          Player who = gson.fromJson(array.get(0), Player.class);
          ArrayList<Card> hand = (ArrayList<Card>) servant.getHand(who);
          ArrayList<String> ids = new ArrayList<>();
          for (Card card : hand) {
              ids.add(card.getId());
              // Add to map for later lookup
              cardMap.put(card.getId(), card);
          }
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(ids));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_GET_FIELD)) {
          Player who = gson.fromJson(array.get(0), Player.class);
          ArrayList<Card> field = (ArrayList<Card>) servant.getField(who);
          ArrayList<String> ids = new ArrayList<>();
          for (Card card : field) {
              ids.add(card.getId());
              // Add to map for later lookup
              cardMap.put(card.getId(), card);
          }
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED,gson.toJson(ids));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_PLAY_CARD)) {
          Player who = gson.fromJson(array.get(0), Player.class);
          String id = gson.fromJson(array.get(1), String.class);
          Card card = lookUpCard(id);
          int index = gson.fromJson(array.get(2), Integer.class);
          Status status = servant.playCard(who, card, index);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(status));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_END_OF_TURN)) {
          servant.endTurn();
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(Status.OK));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_ATTACK_CARD)) {
          Player playerAttacking = gson.fromJson(array.get(0), Player.class);
          Card cardAttacking = lookUpCard(gson.fromJson(array.get(1), String.class));
          Card cardDefending = lookUpCard(gson.fromJson(array.get(2), String.class));
          Status status = servant.attackCard(playerAttacking, cardAttacking, cardDefending);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(status));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_ATTACK_HERO)) {
          Player playerAttacking = gson.fromJson(array.get(0), Player.class);
          Card cardAttacking = lookUpCard(gson.fromJson(array.get(1), String.class));
          Status status = servant.attackHero(playerAttacking, cardAttacking);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(status));
        } else if (requestObject.getOperationName().equals(OperationNames.GAME_USE_POWER)) {
          Player playerAttacking = gson.fromJson(array.get(0), Player.class);
          Status status = servant.usePower(playerAttacking);
          replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(status));
        }
        // Hero calls
        else if (requestObject.getOperationName().startsWith(OperationNames.HERO_PREFIX)){
          Hero servant = lookUpHero(objectID);
          if (requestObject.getOperationName().equals(OperationNames.HERO_GET_MANA)) {
            int mana = servant.getMana();
            replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(mana));
          } else if(requestObject.getOperationName().equals(OperationNames.HERO_GET_HEALTH)){
            int health = servant.getHealth();
            replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(health));
          } else if(requestObject.getOperationName().equals(OperationNames.HERO_CAN_USE_POWER)){
            boolean canUsePower = servant.canUsePower();
            replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(canUsePower));
          } else if(requestObject.getOperationName().equals(OperationNames.HERO_GET_TYPE)){
            String type = servant.getType();
            replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(type));
          } else if(requestObject.getOperationName().equals(OperationNames.HERO_GET_OWNER)){
            Player owner = servant.getOwner();
            replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(owner));
          } else if(requestObject.getOperationName().equals(OperationNames.HERO_GET_EFFECT_DESCRIPTION)){
            String effectDescription = servant.getEffectDescription();
            replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(effectDescription));
          } 
          
          else {replyObject = unknownReplyObject(requestObject);}
        }
        // Card calls
        else if (requestObject.getOperationName().startsWith(OperationNames.CARD_PREFIX)) {
            Card servant = lookUpCard(objectID);
            if (requestObject.getOperationName().equals(OperationNames.CARD_GET_NAME)) {
              String name = servant.getName();
              replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(name));
            } else if (requestObject.getOperationName().equals(OperationNames.CARD_GET_MANA_COST)) {
              int manaCost = servant.getManaCost();
              replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(manaCost));
            } else if (requestObject.getOperationName().equals(OperationNames.CARD_GET_ATTACK)) {
              int attack = servant.getAttack();
              replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(attack));
            } else if (requestObject.getOperationName().equals(OperationNames.CARD_GET_HEALTH)) {
              int health = servant.getHealth();
              replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(health));
            } else if (requestObject.getOperationName().equals(OperationNames.CARD_IS_ACTIVE)) {
              boolean active = servant.isActive();
              replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(active)); 
            } else if (requestObject.getOperationName().equals(OperationNames.CARD_GET_OWNER)) {
              Player owner = servant.getOwner();
              replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(owner)); 
            } else if (requestObject.getOperationName().equals(OperationNames.CARD_GET_EFFECT_DESCRIPTION)) {
              String effectDescription = servant.getEffectDescription();
              replyObject = new ReplyObject(HttpServletResponse.SC_CREATED, gson.toJson(effectDescription)); 
            }

            else {replyObject = unknownReplyObject(requestObject);}
        }
        
        else {replyObject = unknownReplyObject(requestObject);}

    } catch (Exception e) {
      replyObject = new ReplyObject(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,e.getMessage());
    }
  
    return gson.toJson(replyObject);
  }


    // Make a reply object if the request object was not recognized
    private ReplyObject unknownReplyObject(RequestObject requestObject) {
      return new ReplyObject(HttpServletResponse.SC_NOT_IMPLEMENTED,
                  "Server received unknown operation name: '"+requestObject.getOperationName()+"'.");
    }
}
