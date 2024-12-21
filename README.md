# LDTS_T1204 - Alien Free-Way

## Game Description 

In a post-apocalyptic world, the player controls a powerful armed tank battling relentless hordes of alien enemies determined to halt their progress. The player navigates the tank vertically, dodging or engaging enemies in a test of skill and strategy. Starting with a basic weapon, 10 health points, and an empty wallet, the goal is to survive as long as possible while collecting rewards and making tactical decisions to adapt to escalating challenges.

Defeating enemies earns coins, which can be used in a store to purchase upgraded shots or an extra life. Upgraded shots temporarily enhance the tank’s firepower for 10 seconds before reverting to the default shot. Since there is no shot inventory, players must carefully plan the timing of their purchases to maximize their effectiveness in combat.

The store also offers an extra life feature, allowing players to continue their journey without losing progress after death. This provides a crucial second chance to extend gameplay and push for higher scores.

Enemy collisions deal damage to the tank, making precise movement essential to avoid unnecessary damage. Occasionally, power-ups appear on the battlefield, granting temporary advantages and creating moments of opportunity amidst the chaos.

The game implements a shot system that allows the player to fire different types of projectiles based on their equipped shot type. Shots interact dynamically with the environment, damaging enemies on collision.

The game features a static background complemented by an immersive soundtrack that heightens the intensity of the experience. These elements combine to create a dynamic and engaging gameplay environment.

Inspired by _Space Impact_, this version introduces a deeper connection between the player and the gameplay, emphasizing precise movement, strategic purchases, and quick decisions to ensure survival on the road ahead.

This project was developed by *Afonso Pereira* (*up202305652*@fe.up.pt), *João Brás* (*up201001508*@fe.up.pt) and *Rodrigo Leite* (*up202205322*@fe.up.pt). 

## Implemented features 

- **Player Movement**: Control a tank armed with weapons using the arrow keys to move vertically.
- **Enemy Collisions**: Deal damage to the tank when it collides with enemies.
- **Reward System**: Earn coins for defeating enemies.
- **Shop System**: Purchase different types of shots or an extra life using coins.
- **Extra Life System**: Buy an extra life to continue the game without losing your progress.
- **Shot System**: Allows the player to fire projectiles to attack enemies. Each shot type has unique characteristics, such as speed and damage. Players must manage their equipped shot type strategically, as upgrades last for 10 seconds.
- **Different Shot Types**:
    - **Bullet**: Default shot, fast-moving with low damage.
    - **Missile**: A slow-moving shot that deals high damage.
    - **Laser**: A balanced shot with medium damage and speed.
    - **Power Shot**: Three powerful shots with high damage and speed.
- **Different Enemy Types**:
  - **Basic enemies**: Standard speed and low health with straightforward movement.
  - **Fast enemies**: Quick movement, does not deal damage to the player but rewards a high number of coins upon defeat.
  - **Armored enemies**: Equipped with a shield that must be destroyed before damaging the enemy itself.
  - **Healing enemies**: Regenerates health over time.
  - **Stealth enemies**: Becomes invisible temporarily, reappearing unpredictably.
  - **Zig-zag enemies**: Moves in a chaotic zig-zag pattern.
- **Power-Ups**:
  - **Shots**: Temporarily increases the player's shooting speed.
  - **Immunity**: Grants temporary immunity from damage.
  - **Cash**: Temporarily doubles the coins earned by the player.
  - **Slow**: Temporarily reduces the speed of enemies.
  - **Heal**: Restores a portion of the player's health.
- **Connected menus**:
  - **Main Menu**: Start or quit the game.
  - **Mid Game Menu**: Pause, resume or restart the game, gives access to the shop.
  - **Shop Menu**: Access to purchase weapons or the extra life.
  - **Game Over Menu**: Restart or quit the game.
- **Sound Effects**: Includes immersive background music and various sound effects for projectiles and menu navigation.

## Screenshots

The following screenshots illustrate the general look of our game, as well as the divergent functionalities:

### Game Preview
<p style="text-align: center;">  
  <img src="docs/GamePlay1.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 1. Gameplay of Alien Free Way</i></b>  
</p>

### Laser Shot
<p style="text-align: center;">  
  <img src="docs/GamePlay2.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 2. Gameplay of Alien Free Way with laser shot</i></b>    
</p>

#### Menus
<p style="text-align: center;">  
  <img src="docs/MainMenu.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 4. Main Menu</i></b>  
</p>

<p style="text-align: center;">  
  <img src="docs/MidGameMenu.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 5. Mid Game Menu</i></b>  
</p>

<p style="text-align: center;">  
  <img src="docs/ShopMenu.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 5. Shop Menu</i></b>  
</p>

<p style="text-align: center;">  
  <img src="docs/GameOverMenu.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 5. Game Over Menu</i></b>  
</p>

## UML Schema

<p style="text-align: center;">  
  <img src="docs/UML.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 6. UML Schema</i></b>  
</p>

## Design Patterns

We opted to use the **Model-View-Controller** architectural pattern, which divide the implementation into three distinct parts: the model (which holds the data), the controller (which modifies the data of the model) and the view (which show the data and receives user input). These parts interact like this:
<p style="text-align: center;"> 
  <img src="docs/MVC.png"/>
</p>
<p style="text-align: center;">
  <b><i>Fig 7. Model, View and Controller design pattern </i></b>
</p>

#### **Consequences:**
- Easy to manage and maintain code
- Separation of concerns
