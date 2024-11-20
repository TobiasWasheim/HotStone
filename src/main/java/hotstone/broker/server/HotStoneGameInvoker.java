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

import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;

import frds.broker.Invoker;
import frds.broker.ReplyObject;
import frds.broker.RequestObject;
import hotstone.broker.common.OperationNames;
import hotstone.framework.Game;
import hotstone.framework.Player;

/** TODO: Template code for solving the Broker exercises */
public class HotStoneGameInvoker implements Invoker {

  private final Gson gson;
  private final Game servant;

  public HotStoneGameInvoker(Game servant) {
    gson = new Gson();
    this.servant = servant;

  }

  @Override
  public String handleRequest(String request) {
    
    RequestObject requestObject = gson.fromJson(request, RequestObject.class);

    JsonArray array = JsonParser.parseString(requestObject.getPayload()).getAsJsonArray();
    ReplyObject replyObject;

    try {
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
        } else {
          replyObject = new ReplyObject(HttpServletResponse.SC_NOT_IMPLEMENTED,
                  "Server received unknown operation name: '"+requestObject.getOperationName()+"'.");
        }
    } catch (Exception e) {
      replyObject = new ReplyObject(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,e.getMessage());
    }
  
    return gson.toJson(replyObject);
  }
}
