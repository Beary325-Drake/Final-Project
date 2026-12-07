# Final-Project: Turn-Based RPG
Tim Dvorak, Nathan Summers

# Overview
This project is designed to be a turn based RPG, where the user plays the hero. The hero is tasked with traveling through the world to stop one of two great evils, a living mountain, or a fallen monarch.
# Features
The game features a hero creation system, a combat system with varying enemies, skills, and encounters, and a location based progression system. A majority of the game data is stored inside of databases, which pull information like locations and enemies to use in combats.
# Structure
| README.md
| ideas.md (Would remove in final product, however this is a test build and it serves as reference)
| src/
|---| App.java -> Runs the program through Game.java
|   | Game.java -> Runs the game by utilizing the API
|   | GameAPI.java -> Interfaces with the database to give information to Game.java
|   | Character.java -> defines what an entity is in the game. This operates as the superclass for the game.
|   | Player.java -> A subclass of Character.java designed to contain the user's character
|   | Creature.java -> A subclass of Character.java designed to contain all enemies.
|   | Location.java -> Defines what a location is, so that Game.java can call on the database for a location.
|   | Skill.Java -> Defines what a skill is, a baseline for the skill tree
|   | SkillTree.java -> Determines the unlock order of skills so that progression is meaningful.
|   | SkillNode.java -> Defines a node for use in the skill tree, so that unlocks can be sequential.
|   | Effect.java -> Determines the amount of time that a skill's affliction is applied to a char. or creature.
|   | InputHelper.java -> a file made by Claude so that the user's input is accurately digested by system.
| data/
| lib/
| bin/
# How to Run It
Run from App.java, use the terminal to give inputs that make in-game choices. Progress the game as you wish, but note that certain decisions in-game may cut off certain areas.
# Future Implementation Goals
Bosses: Enemies with very high stats that only appear at the last stage of a location. They are in the database, but we didn't have time to implement their functionality
        Currently the information for them is implemented and stored in the code,but it's not used by anything.
Items & Gear: Equipment items that boost the player stats, and allow for someone to reach the final zones
              without min-maxing on skills and other stats.
Companions: Creatures that fight alongside the player. Could be controlled by the user, or use monster logic.
Races & Insintrics: Bonuses that the player can choose before the game starts to affect their stats.
Saves: Implement a means of archiving data for later use, so that someone can quit the game, and then pick up where they left off.
Implement Skills to the database: Currently it's in there but not implemented, because there simply wasn't enough time to alter the project without risking its functionality.
