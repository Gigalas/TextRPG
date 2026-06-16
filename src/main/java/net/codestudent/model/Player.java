package net.codestudent.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Модель игрока.
 * Содержит только данные и формулы — никакого UI.
 * UI-логика (chooseTrait) вынесена в PlayerService.
 */
public class Player extends Character {

    private int level;
    private int gold;
    private int restsLeft;
    private final List<Item> inventory = new ArrayList<>();
    private final List<Trait> traits = new ArrayList<>();

    // Счётчики для формул
    public int numAtkUpgrades;
    public int numDefUpgrades;

    public Player(String name)
    {
        super(name, 100, 0);
        this.level = 1;
        this.gold = 5;
        this.restsLeft = 1;
        this.numAtkUpgrades = 0;
        this.numDefUpgrades = 0;
    }

    @Override
    public int attack()
    {
        return (int) (Math.random() * (xp / 4.0 + numAtkUpgrades * 3 + 3)
                + xp / 10.0 + numAtkUpgrades * 2 + numDefUpgrades + 1);
    }

    @Override
    public int defend()
    {
        return (int) (Math.random() * (xp / 4.0 + numDefUpgrades * 3 + 3)
                + xp / 10.0 + numDefUpgrades * 2 + numAtkUpgrades + 1);
    }

    public int countPotions()
    {
        return (int) inventory.stream()
                .filter(i -> i.type == Item.ItemType.POTION)
                .count();
    }

    public boolean removeOnePotion()
    {
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).type == Item.ItemType.POTION) {
                inventory.remove(i);
                return true;
            }
        }
        return false;
    }

    public void addItem(Item item)
    {
        inventory.add(item);
    }

    public void addTrait(Trait trait)
    {
        traits.add(trait);
        if (trait.type == Trait.TraitType.ATTACK) numAtkUpgrades++;
        else numDefUpgrades++;
    }

    public List<Trait> getTraits()
    {
        return traits;
    }
    public List<Item>  getInventory()
    {
        return inventory;
    }

    public int getLevel()
    {
        return level;
    }
    public void setLevel(int level)
    {
        this.level = level;
    }
    public int getGold()
    {
        return gold;
    }
    public void setGold(int gold)
    {
        this.gold = gold;
    }
    public int getRestsLeft()
    {
        return restsLeft;
    }
    public void setRestsLeft(int r)
    {
        this.restsLeft = r;
    }
}
