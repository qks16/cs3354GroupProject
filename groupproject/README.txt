unique custom feature: chest and key
 - the custom unique feature adds two new item to the game, a chest item (orange tile) and key item (green tile). when the player walks over the chest item, it will add +3 tokens to the amount shown by infocoins. 
   however the player cannot walk over the chest item until after they walk over the key item. this makes it a requirement for the player to "find the key" before they can "unlock" the chest and receive additonal coins.
   when the player walks over the key item, "key" is shown in the info panel letting the player know that they have "found the key" and can now "unlock" the chest/walk over the chest item tile.

test
 - once the game board is set up, there will be a green tile and and orange tile. try to walk over the orange tile and the player should not be allowed to move to its position. walk over the green tile (that represents the key).
  then, walk over the orange tile (that represent the chest). +3 coins are added to coin counter when player walks over orange tile.

Armando Padron - 
I fixed the coin counter so picking up a yellow coin gives you 1 coin, and opening an orange chest with the green key gives you 3. Going back to the same tile won’t give you extra coins.
I fixed the score you see when you reach the exit. Each coin is worth 5 points, and each step takes away 1 point. Bumping into a wall or a locked chest doesn’t count as a step.
I updated the display so you can see your steps, coins, and key status after each move. When you open or reset a level, you start with 0 steps, 0 coins, and no key.
I fixed a bug that could crash the game when you closed the victory message.
I added level4.csv and level5.csv, so there are now five levels to play.
