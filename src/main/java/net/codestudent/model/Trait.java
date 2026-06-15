package net.codestudent.model;

/**
 * Черта персонажа.
 * Разделяет данные черты от логики Player — в будущем легко добавить пассивные эффекты.
 */
public class Trait {

    public enum TraitType { ATTACK, DEFENSE }

    public final String    name;
    public final TraitType type;

    public Trait(String name, TraitType type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public String toString() {
        return name + " [" + (type == TraitType.ATTACK ? "Атака" : "Защита") + "]";
    }
}
