import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Location {
    public enum Rarity {
        COMMON,
        UNCOMMON,
        RARE,
        ULTRA_RARE
    }

    private static final Map<Rarity, Integer> RARITY_WEIGHTS = Map.of(
        Rarity.COMMON, 80,
        Rarity.UNCOMMON, 15,
        Rarity.RARE, 4,
        Rarity.ULTRA_RARE, 1
    );

    private final Map<Rarity, ArrayList<Creature>> spawnPools = new EnumMap<>(Rarity.class);
    private final ArrayList<Location> nextLocations = new ArrayList<>();
    private String name;
    private String description;
    private final int encounterCount;

    public Location(String name, String description, int encounterCount) {
        setName(name);
        setDescription(description);
        this.encounterCount = encounterCount;
        for (Rarity rarity : Rarity.values()) {
            spawnPools.put(rarity, new ArrayList<>());
        }
    }
    public int getEncounterCount() {
    return encounterCount;
    }

    /**
     * Returns a fresh combat creature selected by rarity tier and then by template.
     * Empty rarity pools are excluded from the weighted roll.
     */
    public Creature randomCreature() {
        ArrayList<Rarity> availableRarities = new ArrayList<>();
        int totalWeight = 0;

        for (Rarity rarity : Rarity.values()) {
            if (!spawnPools.get(rarity).isEmpty()) {
                availableRarities.add(rarity);
                totalWeight += RARITY_WEIGHTS.get(rarity);
            }
        }

        if (totalWeight == 0) {
            throw new IllegalStateException("No creature templates configured for location: " + name);
        }

        Random random = new Random();
        int roll = random.nextInt(totalWeight);
        Rarity selectedRarity = null;
        for (Rarity rarity : availableRarities) {
            roll -= RARITY_WEIGHTS.get(rarity);
            if (roll < 0) {
                selectedRarity = rarity;
                break;
            }
        }

        ArrayList<Creature> templates = spawnPools.get(selectedRarity);
        Creature template = templates.get(random.nextInt(templates.size()));
        Creature copy = new Creature(
            template.getName(),
            template.getHealth(),
            template.getDamage(),
            template.getArmor()
        );

        // The constructor gives the copy its own basic attack; copy the template's other skills.
        Skill basicAttack = template.getSkillTree().getRoot().getSkill();
        for (Skill skill : template.getUnlockedSkills()) {
            if (skill != basicAttack) {
                copy.addSkill(new Skill(skill));
            }
        }
        return copy;
    }

    public void addLocation(Location newLocation) {
        nextLocations.add(newLocation);
    }

    public ArrayList<Location> getLocations() {
        return nextLocations;
    }

    public void addSpawn(Rarity rarity, Creature spawn) {
        if (rarity == null || spawn == null) {
            throw new IllegalArgumentException("Rarity and creature template must not be null.");
        }
        spawnPools.get(rarity).add(spawn);
    }

    /** Compatibility helper: creatures added without a rarity are treated as common. */
    public void addSpawn(Creature spawn) {
        addSpawn(Rarity.COMMON, spawn);
    }

    /** Returns a combined snapshot of the non-boss spawn templates. */
    public ArrayList<Creature> getSpawns() {
        ArrayList<Creature> allSpawns = new ArrayList<>();
        for (Rarity rarity : Rarity.values()) {
            allSpawns.addAll(spawnPools.get(rarity));
        }
        return allSpawns;
    }

    public List<Creature> getSpawns(Rarity rarity) {
        return List.copyOf(spawnPools.get(rarity));
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
