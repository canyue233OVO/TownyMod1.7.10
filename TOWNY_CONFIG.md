# Towny Recreation Mod - Configuration Guide

## Overview

This mod recreates the functionality of the Towny plugin for Minecraft 1.7.10. It includes a comprehensive system for towns, nations, wars, espionage, technology trees, and more.

## Core Systems

### 1. Town System

Towns are the basic unit of territorial control in this mod.

**Commands:**
- `/t create <name>` - Create a new town
- `/t info` - View town information
- `/t list` - List all towns
- `/t invite <player>` - Invite a player to join your town
- `/t claim <region_type>` - Claim a chunk for your town
- `/t unclaim` - Unclaim a chunk
- `/t storehouse` - Access the town storehouse

**Town Features:**
- **Mayor**: The town creator and leader
- **Residents**: Players who are members of the town
- **Bank**: Shared treasury that can hold currency
- **Population**: Affects claim limits and resource production
- **Claimed Chunks**: Territory controlled by the town

### 2. Nation System

Nations are groups of towns unified under a common ideology and leadership.

**Commands:**
- `/n create <name> <ideology>` - Create a new nation
- `/n info` - View nation information
- `/n list` - List all nations
- `/n policy` - Access the national policy system

**Nation Features:**
- **Leader**: The nation creator and primary decision maker
- **Members**: Towns that have joined the nation
- **Ideology**: The governing system (Monarchist, Democratic, Communist, etc.)
- **Policies**: National policies that affect gameplay
- **Technology Tree**: Shared research progress

### 3. Population System

Population is a key resource that drives your town's growth and capabilities.

**Population Types:**
- **Base Population**: Total population of the town
- **Workable Population**: Active population that can work (converted at 5% per hour)
- **Maximum Claims**: Determined by population size

**Population Features:**
- Automatic conversion of population to workable population
- Random resource production per hour based on population
- Death penalties: Players dying consume 1 workable population

### 4. Block Claiming System

Players can claim chunks for various purposes.

**Region Types:**
- **Residential**: Housing and population centers
- **Mining**: Resource extraction sites
- **Admin**: Government and administrative buildings
- **Industrial**: Factories and manufacturing
- **Research**: Technology and research centers

**Claiming Features:**
- Each region produces different resources
- Health values: Normal chunks (12 HP), Core chunks (60 HP)
- Siege mechanics during wars

### 5. Spy System

Sophisticated espionage system for intelligence gathering and infiltration.

**Commands:**
- `/spy action` - Perform a spy action (3-hour cooldown)
- `/spy status` - Check your spy status

**Spy Features:**
- Three-hour cooldown between actions
- Tech point theft (50 tech points per successful action)
- Infiltration with detection risk
- Strike capability after 10 successful actions
- Various statuses: Active, Discovered, Retired

### 6. War System

Complex warfare system with multiple declaration types and mechanics.

**Commands:**
- `/war declarationwar <target> <casus> - Start war justification
- `/war list` - Show all active wars
- `/war openwar <target>` - Declare open war (after justification)
- `/war surrender` - Surrender in your war
- `/war armistice [accept|deny]` - Handle peace offers

**War Features:**
- **Justification Period**: Time required before actual war
- **Casus Belli** (reasons for war):
  - Ideology Different (7 days)
  - Territorial Expansion (7 days)
  - Core Territory (3 days)
  - Ideological Support (5 days)
  - Revenge (3 days)
  - Previous War (1 day)
  - Rebellion (1 hour)

**War Mechanics:**
- Chunk health system during siege
- Battle scoring system
- Territory occupation mechanics
- Defeat conditions

### 7. Treaty System

Post-war resolution system with multiple options.

**Treaty Options (per nation gets 7 slots):**
- **Reparations**: Steal 12.5% of enemy treasury (20 points, 1 slot)
- **Humiliation**: Reduce influence by 20 for 3 days (40 points, 2 slots)
- **Puppet State**: Force nation into puppet status (160 points, 4 slots)
- **Territory Occupation**: Occupy enemy towns (1 slot)

**War Scoring:**
- Kill: 0.1 points
- Territory captured: 5 points
- Town eliminated: 80 points
- Nation eliminated: 300 points

### 8. Tech Tree System

Research-based progression system for both towns and nations.

**Features:**
- Town-specific technology research
- Nation-wide technology advancement
- Prerequisites and dependency chains
- Tech points from science regions
- Unlock new capabilities through research

**Tech Types:**
- Military technologies
- Economic technologies
- Administrative technologies
- Science technologies

### 9. National Policy System

Governance and decision-making framework.

**Commands:**
- `/n policy` - Open the policy interface (leaders only)

**Policy Features:**
- Ideology-specific policy trees
- Decision system with political point costs
- Long-term effects on gameplay
- Passive bonuses from selected policies

### 10. Production System

Manufacturing and resource generation system.

**Features:**
- Industrial zones produce goods
- Military production (weapons)
- Civilian production (resources)
- Tech tree prerequisites
- Policy effects on production rates

## Configuration Files

The mod can be configured through YAML files in the world save folder.

### Key Configuration Areas:
- Population conversion rates
- Region production values
- War duration limits
- Spy action cooldowns
- Treaty slot allocations
- Tech tree definitions

## Statistics and Tracking

The mod tracks:
- Town population growth
- Resource production
- War casualties
- Technology progress
- Economic indicators
- Diplomatic relations

## Gameplay Tips

1. **Early Game**: Focus on growing population and claiming resources
2. **Mid Game**: Research technologies and build alliances
3. **Late Game**: Engage in diplomacy, trade, and warfare
4. **Economy**: Balance spending with income from regions
5. **Diplomacy**: Use policies and spies for diplomatic advantage

## Admin Commands

Administrators have access to additional commands:
- `/ta war set [town]/[nation] lose` - Force war loss
- `/ta war over [town]/[nation] [treaty]` - Force war end
- Town and nation management commands
