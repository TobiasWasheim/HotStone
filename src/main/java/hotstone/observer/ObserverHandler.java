/*
 * Copyright (C) 2022-2024. Henrik BÃ¦rbak Christensen, Aarhus University.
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

package hotstone.observer;

import java.util.ArrayList;
import java.util.List;

import hotstone.framework.Card;
import hotstone.framework.Player;

/** A default implementation of the Subject role of a GameObserver. It
 * supports notification of all events coming from a Game instance.
 *
 * So instead of implementing your own 'addObserver' and notifyAllAboutX
 * methods, you simply use the 2nd principle 'Favor object composition'
 * and declare an instance of this role and let it handle all the
 * observer notifications.
 */

public class ObserverHandler {
  private List<GameObserver> observerList = new ArrayList<>();

  public void addObserver(GameObserver observer) {
    observerList.add(observer);
  }

  public void onPlayCard(Player who, Card card, int atIndex) {
    System.out.println("onPlayCard test");
    observerList
            .forEach( gameObserver -> gameObserver.onPlayCard(who, card, atIndex) );
  }

  public void onChangeTurnTo(Player playerBecomingActive) {
    observerList
            .forEach( gameObserver -> gameObserver.onChangeTurnTo(playerBecomingActive) );
  }

  public void onAttackCard(Player playerAttacking, Card attackingCard, Card defendingCard) {
    observerList
            .forEach( gameObserver -> gameObserver.onAttackCard(playerAttacking,
                    attackingCard, defendingCard) );
  }

  public void onCardUpdate(Card card) {
    observerList
            .forEach( gameObserver -> gameObserver.onCardUpdate(card));
  }

  public void onCardRemove(Player who, Card card) {
    observerList
            .forEach( gameObserver -> gameObserver.onCardRemove(who, card));
  }

  public void onAttackHero(Player playerAttacking, Card attackingCard) {
    observerList
            .forEach( gameObserver
                    -> gameObserver.onAttackHero(playerAttacking,attackingCard ));
  }

  public void onHeroUpdate(Player who) {
    System.out.println("onheroupdate test");
    observerList
            .forEach( gameObserver -> gameObserver.onHeroUpdate(who));
  }

  public void onUsePower(Player who) {
    observerList
            .forEach( gameObserver -> gameObserver.onUsePower(who));
  }

  public void onGameWon(Player playerWinning) {
    observerList
            .forEach( gameObserver -> gameObserver.onGameWon(playerWinning));
  }

  public void onCardDraw(Player who, Card drawnCard) {
    observerList
            .forEach( gameObserver -> gameObserver.onCardDraw(who, drawnCard));
  }
}