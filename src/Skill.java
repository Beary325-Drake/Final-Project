public class Skill 
{
    private String name;
    private int power;
    private boolean unlocked;
    /**
     * the mana cost of using the skill
     */
    private int cost;
    /**
     * how many turns the skill is currently on cooldown for
     */
    private int cooldown;
    /**
     * the number of turns that the skill gets put on cooldown for when used
     */
    private int maxCooldown;
    /**
     * for spells that last for a time, this is how many turns they last
     */
    private int duration;
    /**
     * add more types later on, and keep track of what they do here
     * example of assigning a skill with an enum:
     * skill.setSkillType(SkillType.HEAL);
     * 
     * ATTACK: deals damage to a chosen target
     * HEAL: heals self
     * MAXHEALTH: increases max health
     * STRENGTH: provides a temp damage buff
     */
    public static enum SkillType
    {
        ATTACK, HEAL, MAXHEALTH, STRENGTH
    }

    private SkillType type;


    public Skill(String name, SkillType type, int cost, int power, int maxCooldown, int duration)
    {
        this.setName(name);
        this.setSkillType(type);
        this.setCost(cost);
        this.setPower(power);
        this.setMaxCooldown(maxCooldown);
        this.setCooldown(0);
        this.setDuration(duration);
        this.setUnlocked(false);
    }

    /**
     * copy constructor, makes an independent copy of a skill so that characters don't share cooldowns
     */
    public Skill(Skill other)
    {
        this(other.getName(), other.getSkillType(), other.getCost(), other.getPower(), other.getMaxCooldown(), other.getDuration());
    }

    public void setDuration(int duration)
    {
        this.duration = duration;
    }

    public int getDuration()
    {
        return this.duration;
    }

    public void setUnlocked(boolean unlocked)
    {
        this.unlocked = unlocked;
    }

    public boolean getUnlocked()
    {
        return this.unlocked;
    }

    public void setCost(int cost)
    {
        this.cost = cost;
    }

    public int getCost()
    {
        return this.cost;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return this.name;
    }

    public void setCooldown(int cool)
    {
        this.cooldown = Math.clamp(cool, 0, maxCooldown);
    }

    public int getCooldown()
    {
        return this.cooldown;
    }

    public void setMaxCooldown(int cool)
    {
        this.maxCooldown = cool;
    }

    public int getMaxCooldown()
    {
        return this.maxCooldown;
    }

    public void setPower(int power)
    {
        this.power = power;
    }

    public int getPower()
    {
        return this.power;
    }

    public void setSkillType(SkillType type)
    {
        this.type = type;
    }

    public SkillType getSkillType()
    {
        return this.type;
    }

    /**
     * uses a switch case and the type to do stuff
     */
    public void useSkill(Character user, Character target)
    {
        
        switch (type)
        {
            case SkillType.ATTACK:
            {
                int finalDamage = Math.max(power + user.getBonusDamage() - target.getArmor(), 0);
                target.setHealth(target.getHealth() - finalDamage);
                System.out.println(user.getName() + " attacks the " + target.getName() + ", dealing " + finalDamage + " damage!");
                break;
            }

            case SkillType.HEAL:
            {
                user.setHealth(user.getHealth() + power);
                System.out.println(user.getName() + " heals for " + power + " health!");
                break;
            }

            case SkillType.MAXHEALTH:
            {
                user.addEffect(new Effect(duration, power, type));
                System.out.println(user.getName() + " gains " + power + "  maximum health for " + duration + " turns!");
                break;
            }

            case SkillType.STRENGTH:
            {
                user.addEffect(new Effect(duration, power, type));
                System.out.println(user.getName() + " is empowered with " + power + " extra damage for " + duration + " turns!");
                break;
            }
        }
        cooldown = maxCooldown;
        user.setMana(user.getMana() - cost);
    }

    
}
