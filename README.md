# LDTS_T1204 - Alien Free-Way

## Project Idea 

In an apocalyptic situation, the player will control an armed tank, facing hordes of aliens and bosses who will try to prevent the player from progressing by firing in their direction. Initially, the player will be equipped with a basic weapon, three lives and an empty wallet. Since the aim is to survive as long as possible, there will be a store with no access restrictions where the player can buy weapons, ammunition and extra lives.

During the game, some power-ups will also appear on the screen, offering the player temporary advantages if they manage to collect them.
Each time the player defeats an enemy, they receive a reward that converts into coins in their wallet. In addition, as the player progresses, the value of the reward increases, in line with the increasing difficulty, with faster and stronger enemies.

The player will be free to expand their weapon inventory. This inventory will include weapons with different firing speeds, sound effects and damage. During the game, it will be possible to switch between the available weapons.

The player will have is highest score, which will be highlighted in the menus. The game will have a static background and a soundtrack appropriate to the situation.

We were inspired by the game “SpaceImpact” for our project, and our version will have a more interactive connection with the player, as they will have to make decisions about their future on the road.

This project was developed by *Afonso Pereira* (*up202305652*@fe.up.pt), *João Brás* (*up201001508*@fe.up.pt) and *Rodrigo Leite* (*up202205322*@fe.up.pt). 

## Planned features 

- **Basic Gameplay**: Control an armed tank, fight hordes of aliens and bosses, and survive as long as possible.
- **Store System**: Buy weapons, ammunition, and extra lives using coins earned from defeating enemies.
- **Power-Ups**: Collect temporary advantages, such as increased firepower or speed boosts.
- **Reward System**: Earn coins and rewards for defeating enemies, with increasing value as the game progresses.
- **Weapon Inventory**: Expand and switch between different weapons with unique firing speeds, sound effects, and damage.
- **High Score Tracking**: Display the player's highest score in the menus.
- **Dynamic Difficulty**: Increasing difficulty as the player progresses, with faster and stronger enemies.
 
## Mockups

<p style="text-align: center;">  
  <img src="docs/GamePlay1.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 1. Mockup of Gameplay</i></b>  
</p>

<p style="text-align: center;">  
  <img src="docs/GamePlay2.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 2. Mockup of Gameplay</i></b>    
</p>

<p style="text-align: center;">  
  <img src="docs/GamePlay3.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 3. Mockup of Gameplay</i></b>  
</p>

<p style="text-align: center;">  
  <img src="docs/MainMenu.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 4. Mockup of Main Menu</i></b>  
</p>

<p style="text-align: center;">  
  <img src="docs/MidGameMenu.png"/>  
</p>  
<p style="text-align: center;">  
  <b><i>Fig 5. Mockup of Mid Game Menu</i></b>  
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
