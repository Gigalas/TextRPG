package net.codestudent.model;

/**
 * Предмет в инвентаре.
 * Легко расширяется: добавь тип ItemType и эффект Effect — и у тебя полноценная система предметов.
 */
public class Item {

    public enum ItemType
    {
        POTION,
        WEAPON,
        ARMOR
    }

    public final String name;
    public final ItemType type;
    public final int value;   // Стоимость в золоте
    public final int power;   // Мощность эффекта (HP восстановления, бонус атаки, и т.д.)

    public Item(String name, ItemType type, int value, int power)
    {
        this.name  = name;
        this.type  = type;
        this.value = value;
        this.power = power;
    }

    @Override
    public String toString() {
        return name + " (сила: " + power + ", цена: " + value + "g)";
    }
}
