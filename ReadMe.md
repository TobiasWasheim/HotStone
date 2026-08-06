# HotStone

<img width="50%" height="50%" src="HotStoneTitleImage.png">

## Introduction
A copy of the popular multiplayer game *Hearthstone*. Players take turns drawing and playing cards. Each player has a limited amount
of mana they can spend on playing cards. Each player also has a hero. The aim of the game is to kill the opponent's hero. Cards can be played on the battlefield and attack the opponent's cards and hero. The first player to destroy the opponent's player win. The game also includes a hero power that a player can active during the player's turn. The game
has eight versions that players can choose among.

## Game Versions
- AlphaStone 
    - Both players plays with the herotype "Baby".
    - Both players play with the "Spanish Deck".
    - At the start of each player's turn, the mana crystals available is always three.
    - Player Findus wins after 4 rounds. 
- BetaStone
    - BetaStone is identical to AlphaStone except for the following changes below.
    - The amount of mana available to a player is equal to the number of turns the player had. The maximal value of mana is 7.
    - The winner is the player that decreases the opponent's hero's health to zero or less.
- GammaStone
    - GammaStone is identical to AlphaStone except for the following changes below.
    - Findus plays "ThaiChef" and Peddersen plays "DanishChef" as heros.
    - The winner is the player that first manages to clear the opponent's field of minions. This condition only applies after the game has passed round 3. If both player's field is empty after round 3, Peddersen wins.
- DeltaStone
    - DeltaStone is identical to AlphaStone except for the following changes below.
    - Each turn starts with 5 mana available for the hero.
    - Each player has two of the deck "Dish Deck".
    - The cards are shuffled randomly into the player's decks such that the first card in the deck costs one mana, the second two mana or less, the third card four mana or less.
- ZetaStone
    - ZetaStone is identical to AlphaStone except for the following changes below.
    - The winner is the player that clears the opponent's field after round 3.
    - In case the game lasts more than 6 rounds, then the winner is the player that first defeats the opponent's hero.
- EpsilonStone
    - EpsilonStone is identical to AlphaStone except for the following changes below.
    - Findus plays "FrenchChef and Peddersen plays "ItalianChef".
- EtaStone
    - EtaStone is identical to DeltaStone except for the following changes below.
    - Each player plays with the deck "Effect Dish Deck". 
- SemiStone
    - The algorithm of BetaStone is used for mana production.
    - The algorithm of BetaStone is used to find the winner.
    - Findus and peddersen are assigned one of the heros ThaiChef, DanishChef, FrenchChef or ItalianChef randomly.
    - The alogrithm of EtaStone is used for deck building.

## Information about Cards, Decks, and Heros

### Cards
Each player has a deck that they draw cards from. When it is a player's turn, a single card is drawn into the player's hand. The cards in the player's hand can be played onto 
the battlefield. After a card is played on the battlefield, it is inactive for one turn. The cards can attack opponent's cards or hero. Each card has three attributes: Mana, attack, and health. Some cards also has effects. 
- **Mana Cost**: Mana is a value 0-7 which is the cost of playing the card from the hand to the field. 
- **Attack**: The attack strength of a card which can be infliced on an opponent card or hero.
- **Health**: The health of a card. A card or hero loses health if attacked. If a card's health is zero or below it is then removed from the battlefield.
### Spanish Deck
| Name   | Attributes (mana cost, attack , health) |
| :------| :--------------------------------------:|
| Uno    | (1, 1, 1)                               |
| Dos    | (2, 2, 2)                               |
| Tres   | (3, 3, 3)                               |
| Cuatro | (2, 3, 1)                               |
| Cinco  | (3, 5, 1)                               |
| Seis   | (2, 1, 3)                               |
| Siete  | (3, 2, 4)                               |

### Dish Deck
| Name         | Attributes (mana cost, attack , health) |
| :------------| :--------------------------------------:|
| Brown Rice   | (1, 1, 2)                               |
| French Fries | (1, 2, 1)                               |
| Green Salad  | (2, 2, 3)                               |
| Tomato Salad | (2, 3, 2)                               |
| Poke Bowl    | (3, 2, 4)                               |
| Pumpkin Soup | (4, 2, 7)                               |
| Noodle Soup  | (4, 5, 3)                               |
| Spring Rolls | (5, 3, 7)                               |
| Baked Salmon | (5, 8, 2)                               |

### Effect Dish Deck
| Name         | Attributes (mana cost, attack , health) | Effect                                   |
|:-------------|:---------------------------------------:|:-----------------------------------------|
| Brown Rice   | (1, 1, 1)                               | Deal 1 damage to opponent hero.          |
| French Fries | (1, 2, 1)                               |                                          |
| Green Salad  | (2, 2, 3)                               |                                          |
| Tomato Salad | (2, 2, 2)                               | Add +1 attack to random minion.          |
| Poke Bowl    | (3, 2, 3)                               | Restore +2 health to hero.               |
| Pumpkin Soup | (4, 2, 7)                               |                                          |
| Noodle Soup  | (4, 5, 3)                               | Draw a card.                             |
| Spring Rolls | (5, 3, 5)                               | Destroy a random opponent minion.        |
| Baked Salmon | (5, 7, 6)                               | Add +2 attack to random opponent minion. |

### Heros
| Name        | Ability | Effect                                                            | 
|:------------|:--------|:------------------------------------------------------------------|
| Baby        | Cute    |                                                                   |
| ThaiChef    | Chili   | Decrease the opponent hero's health by 2                          |
| DanishChef  | Sovs    | Summon a special minion "Sovs" of value (attack, health) = (1, 1) |
| FrenchChef  | Redwine | Pick a random opponent minion and decrease its health by 2        |
| ItalianChef | Pasta   | Add 2 attack to a minion                                          |

## Code Structure

The is project divided into two catagories: Source code and tests. Inside the source code folder, we find the code
for the game logic, the code that connects the server and client, and the graphical user interface.

``` 
HotStone/src/
├── main/java/hotstone/
│   ├── broker/
│   ├── decorator/
│   ├── doubles/
│   ├── factories/
│   ├── framework/
│   ├── main/
│   ├── observer/
│   ├── privateinterfaces/
│   ├── standard
│   ├── variants
│   └── view
└── test/java/hotstone/
    ├── broker/
    ├── domain2gui/
    ├── figuretestcase
    ├── gui2domain
    ├── standard/  
    ├── testClasses/ 
    └── utility/
```

### Source Code

The code is based on object-oriented programming with compositional and responsibility-centric design to build 
independent units that communicate with each other. Each unit has its own set of responsibilites. The three main 
units are `Game`, `Card`, and `Hero`. The sets of responsibilites for the different roles are stated with interfaces
in `framework/`. THe implementation of the three main classes can be found in `main/java/hotstonestandard/`.


To handle the variants for different game versions we have used the Strategy Pattern. The various implementations of each
strategy can be found in `variants/`. To avoid having to choose the specific combinations of variants when creating a game, 
we have used the Abstract Factory Pattern that bundles the correct combinations of strategies.  


For server-client architecture we use the [broker pattern](https://dl.acm.org/doi/fullHtml/10.1145/3593663.3593674) [fig. 1] to handle communcation. The broker pattern is implemented in `broker/`.
On the server side, we use the already existing implementation of `Game` to handle the game state and implemented an invoker to
handle server replies to the client. On the client-side, we implemented a proxy pattern that calls a requesthandler that sends
requests to the server and waits for replies. The requesthandler is a [broker framework](https://pure.au.dk/portal/en/publications/frdsbroker-library-a-teaching-oriented-implementation-of-the-brok/). 


At last, to draw the GUI we used the `Minidraw` framework. The concrete implementation of that framework to make an interactive GUI
can be found in `view/`. 

### Tests
One of the main approaches to developing the game has been test-driven development. All features of the game have been tested while 
they were being implemented. One of the big advantage of this approach has been that it is easy to find bugs when implementing new 
features or modifying the source code. 


Due to the fact that we have been using an object-oriented and compositional approach, it is possible to make unit tests for most of the 
source code including Broker. We have also created Stub Tests, Spy Tests, and integration tests in the process of testing the source code. All these tests
are automatic with the exception of the GUI. Those tests are semi-automatic.

## Installation
Clone the repository
```
git clone https://github.com/tobiaswasheim/hotstone.git
```
Running the application requires [Gradle](https://gradle.org/) and Java 17+. To run the application
```
gradlew hotstoneseat --args=[gGameVersion]
```
or alternatively to run HotStone as a server and with clients
```
gradlew hotstoneServer
gradlew hotstoneClientFindus
gradlew hotstoneClientPeddersen
```