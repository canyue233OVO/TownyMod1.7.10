# Towny Recreation Mod - Development Guide

## Project Initialization Complete ✅

This document describes the initial setup of the Towny Recreation mod for Minecraft 1.7.10. The mod recreates the Towny plugin functionality with a comprehensive game system involving towns, nations, wars, espionage, and more.

## What Has Been Completed

### 1. Project Configuration
- ✅ Updated mod properties (name, id, package)
- ✅ Set version to 1.0.0.0
- ✅ Created appropriate package structure
- ✅ Updated mcmod.info with mod description

### 2. Core Data Structures
The following classes represent the main game entities:

- **Town.java** - Towns with:
  - Mayor and residents
  - Bank/treasury system
  - Population tracking (total and workable)
  - Claimed chunks
  - Region productivity tracking

- **Nation.java** - Nations with:
  - Leader and member towns
  - Ideology system
  - Bank/treasury
  - Policy tree
  - Technology research

- **War.java** - Warfare system with:
  - Attacker/defender tracking
  - War states (justifying, active, armistice, resolved)
  - Casus Belli (reason for war)
  - Participant tracking and scores
  - Duration and justification timing

- **ChunkClaim.java** - Territory system with:
  - Region types (residential, mining, admin, industrial, research)
  - Health system (12 HP for normal, 60 HP for core)
  - Town ownership

- **Spy.java** - Espionage system with:
  - Activity tracking
  - Status management (active, discovered, retired)
  - Action cooldown (3 hours)

### 3. Manager Systems (Singletons)
Each manager handles a specific game system:

- **TownyManager** - Central data registry for all entities
- **PopulationManager** - Population conversion and resource generation
- **WarManager** - War state management and timing
- **TechTreeManager** - Technology research tracking
- **SpyManager** - Spy action processing
- **EconomyManager** - Financial transactions and calculations
- **DataManager** - World data persistence

### 4. Command System
Fully functional command handlers for player interaction:

- **/t** (CommandTown) - Town management
  - `/t create <name>` - Create a town
  - `/t info` - View town details
  - `/t list` - List all towns
  - `/t invite <player>` - Invite players
  - `/t claim <type>` - Claim chunks
  - `/t unclaim` - Unclaim chunks
  - `/t storehouse` - Access town storage

- **/n** (CommandNation) - Nation management
  - `/n create <name> <ideology>` - Create a nation
  - `/n info` - View nation details
  - `/n list` - List all nations
  - `/n policy` - Access policy system

- **/war** (CommandWar) - Warfare commands
  - `/war declarationwar <target> <casus>` - Declare war justification
  - `/war list` - List active wars
  - `/war openwar <target>` - Start open war
  - `/war surrender` - Surrender
  - `/war armistice [accept|deny]` - Handle peace

- **/spy** (CommandSpy) - Espionage commands
  - `/spy action` - Perform spy action (3-hour cooldown)
  - `/spy status` - Check spy status

- **/ta** (CommandTownyAdmin) - Admin commands (permission level 3)
  - `/ta town <action> <name>` - Manage towns
  - `/ta nation <action> <name>` - Manage nations
  - `/ta war <action> <entity>` - Manage wars
  - `/ta reset` - Reset all data

### 5. Configuration System
- **TownyConfig.java** - Centralized configuration constants:
  - Population conversion rates
  - Region production values
  - War mechanics (durations, health values)
  - Spy cooldowns and theft amounts
  - Treaty system parameters
  - Scoring system

### 6. Event Handling
- **PlayerEventHandler** - Player events:
  - Death penalty (consumes workable population)
  - Login/logout tracking
  
- **WorldTickListener** - Server tick events:
  - Population updates (every 72000 ticks / 1 hour)
  - War state updates (every 100 ticks / 5 seconds)

### 7. Utilities
- **TownyUtil.java** - Helper functions:
  - Adjacent chunk calculation
  - Population ratio calculations
  - War time validation (6:00-22:00)
  - Time formatting

### 8. Documentation
- **TOWNY_CONFIG.md** - User configuration guide
- **IMPLEMENTATION_STATUS.md** - Development roadmap
- **DEVELOPMENT_GUIDE.md** - This file

## Architecture Overview

```
┌─────────────────────────────────────────────┐
│   TownyRecreation (Main Mod Entry)          │
├─────────────────────────────────────────────┤
│  CommonProxy & ClientProxy                  │
│  - Command Registration                     │
│  - Event Handler Registration               │
│  - Initialization                           │
├─────────────────────────────────────────────┤
│  Command Layer                              │
│  /t /n /war /spy /ta                        │
├─────────────────────────────────────────────┤
│  Manager Layer (Singleton Pattern)          │
│  - TownyManager (Central Registry)          │
│  - WarManager, EconomyManager, etc.        │
├─────────────────────────────────────────────┤
│  Data Layer                                 │
│  - Town, Nation, War, ChunkClaim, Spy       │
├─────────────────────────────────────────────┤
│  Event/Listener Layer                       │
│  - PlayerEventHandler                       │
│  - WorldTickListener                        │
└─────────────────────────────────────────────┘
```

## Key Concepts

### Population System
- **Base Population**: Total population of a town
- **Workable Population**: Population available for work (5% per hour conversion)
- **Chunk Limits**: 1 chunk per 100 population
- **Death Penalty**: Each player death costs 1 workable population

### War System
- **Justification Phase**: Time required before war (3 days - 7 days depending on casus)
- **Active Phase**: Actual warfare with chunk health system
- **Resolution**: Victory, defeat, or armistice
- **Treaty Phase**: Reparations, humiliation, puppeting, occupation

### Economic System
- Towns and nations have banks/treasuries
- Daily income from claimed territories
- Maintenance costs based on population
- Tribute system for puppet states

### Technology System
- Town-level research
- Nation-level research
- Prerequisites and dependency chains
- Unlocks new capabilities

## How to Extend

### Adding a New Command
1. Create a class extending `CommandBase` in the `command/` package
2. Implement required methods: `getCommandName()`, `processCommand()`, etc.
3. Register in `CommonProxy.serverStarting()`

### Adding a New Manager
1. Create a singleton manager class
2. Add methods for the system you're managing
3. Store data in `TownyManager` or separately
4. Call from appropriate event handlers or commands

### Adding Event Handling
1. Create event handler class with `@SubscribeEvent` methods
2. Register in `CommonProxy.init()` for both MinecraftForge and FMLCommonHandler buses

### Adding Configuration
1. Add constants to `TownyConfig.java`
2. Reference constants throughout the code
3. Document in `TOWNY_CONFIG.md`

## Testing the Mod

### Basic Commands
```
/t create TestTown          # Create a town
/n create TestNation Demo   # Create a nation
/t info                     # Check town info
/n list                     # List all nations
/war list                   # Check wars
/spy status                 # Check spy status
```

### Admin Commands (Op only)
```
/ta town info TestTown
/ta nation info TestNation
/ta war list
/ta reset confirm
```

## Performance Optimization Tips

1. **Population Updates**: Currently run hourly; could batch updates
2. **War Calculations**: Run every 5 seconds; could optimize chunk health calc
3. **Memory**: Using UUID keys with HashMap; consider EntityMap for entity references
4. **Tick Handlers**: Minimal work per tick; good performance impact

## Known Limitations

1. Data is stored only in memory; needs persistence system implementation
2. No GUI/screens yet; all interaction through commands
3. Chunk claiming visual feedback not implemented
4. War mechanics framework exists but active warfare not fully implemented
5. Technology tree system needs UI and progression

## Next Steps for Development

### Priority 1: Core Gameplay
- [ ] Implement block claiming mechanics
- [ ] Create town storehouse with GUI
- [ ] Implement chunk health system for wars
- [ ] Add chunk occupation mechanics

### Priority 2: User Interface
- [ ] Create town/nation management GUIs
- [ ] Build technology tree UI
- [ ] Implement policy selection screens
- [ ] Create war declaration UI

### Priority 3: Advanced Features
- [ ] Complete spy infiltration system
- [ ] Implement production line factories
- [ ] Build trade system
- [ ] Create alliance/diplomacy system

### Priority 4: Polish
- [ ] Add visual effects and sounds
- [ ] Create notification system
- [ ] Build statistics/leaderboard
- [ ] Add more admin commands

## Troubleshooting

### Commands Not Working
- Check that commands are registered in `CommonProxy.serverStarting()`
- Verify player has correct permission level
- Check for typos in command names

### Data Not Persisting
- The persistence system is just a framework; actual NBT saving not implemented
- All data is lost on server restart currently

### Events Not Firing
- Ensure handlers are registered in both MinecraftForge.EVENT_BUS and FMLCommonHandler
- Check `@SubscribeEvent` annotations are present
- Verify event class names are correct for 1.7.10 version

## References

- Towny Plugin: http://wiki.playat.ch/en/towny
- Hearts of Iron 4: War/treaty system inspiration
- EU4: Nation/policy system inspiration
- Minecraft Forge 1.7.10 Documentation
- GTNH Convention Plugins

---

**Last Updated**: 2024
**Version**: 1.0.0.0
**Status**: Initial Implementation Complete ✅
