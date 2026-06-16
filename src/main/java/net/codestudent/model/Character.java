package net.codestudent.model;

/**
 * Базовый абстрактный класс для всех персонажей.
 * Содержит только данные — никакой логики UI или игры.
 */
public abstract class Character {

    public String name;
    public int maxHp;
    public int hp;
    public int xp;

    public Character(String name, int maxHp, int xp)
    {
        this.name  = name;
        this.maxHp = maxHp;
        this.xp    = xp;
        this.hp    = maxHp;
    }

    /** Возвращает значение атаки за этот ход */
    public abstract int attack();

    /** Возвращает значение защиты за этот ход */
    public abstract int defend();

    public boolean isAlive() {
        return hp > 0;
    }

    /** Нанести урон персонажу (hp не уходит ниже 0) */
    public void takeDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }

    /** Восстановить HP, не превышая maxHp */
    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
    }
}
