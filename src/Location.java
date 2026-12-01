import java.util.Random;
import java.util.ArrayList;
public class Location 
{
    private ArrayList<Creature> spawnList;
    private ArrayList<Location> nextLocations;
    private String name;
    private String description;

    public Location(String name, String description)
    {
        setName(name);
        setDescription(description);
        spawnList = new ArrayList<Creature>();
        nextLocations = new ArrayList<Location>();
    }

    /**
     * returns a copy of a randomly chosen creature from the spawn pool
     */
    public Creature randomCreature()
    {
        Random rand = new Random();
        int randIndex = Math.clamp(rand.nextInt(spawnList.size()), 0, spawnList.size());
        Creature chosen = spawnList.get(randIndex);
        Creature copy = new Creature(chosen.getName(), chosen.getHealth(), chosen.getDamage(), chosen.getArmor());

        // the constructor already gives the copy its own basic attack, so copy over every other skill the template has
        Skill basicAttack = chosen.getSkillTree().getRoot().getSkill();
        for (Skill skill : chosen.getUnlockedSkills())
        {
            if (skill != basicAttack)
            {
                copy.addSkill(new Skill(skill));
            }
        }
        return copy;
    }

    public void addLocation(Location newLocation)
    {
        nextLocations.add(newLocation);
    }

    public ArrayList<Location> getLocations()
    {
        return nextLocations;
    }

    public void addSpawn(Creature spawn)
    {
        spawnList.add(spawn);
    }

    public ArrayList<Creature> getSpawns()
    {
        return spawnList;
    }

    public String getName()
    {
        return this.name;
    }

    public void setName(String name)
    {
        this.name = name;  
    }

    public String getDescription()
    {
        return this.description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }
}
