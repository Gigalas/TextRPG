package net.codestudent.model;

/**
 * Модель противника.
 * Статы масштабируются от опыта игрока — чем сильнее игрок, тем сложнее враг.
 */
public class Enemy extends Character {

    private final int level;

    public Enemy(String name, int playerXp, int level)
    {
        super(
            name,
            (int) (Math.random() * playerXp / 3.0 + 5),
            (int) (Math.random() * (playerXp / 4.0 + 2) + 1)
        );
        this.level = level;
    }

    @Override
    public int attack() {
        // Враг атакует на основе XP игрока (который хранится в xp-поле через конструктор)
        return (int) (Math.random() * (xp / 4.0 + 1) + xp / 4.0 + 3);
    }

    @Override
    public int defend() {
        return (int) (Math.random() * (xp / 4.0 + 1) + xp / 4.0 + 3);
    }

    public int getLevel() { return level; }
}
