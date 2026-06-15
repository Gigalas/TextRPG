package net.codestudent.data;

import net.codestudent.model.Trait;
import java.util.List;

/**
 * Все доступные черты персонажа.
 * Хочешь добавить новую черту? Просто допиши в список.
 */
public class TraitData {

    public static final List<Trait> ATTACK_TRAITS = List.of(
        new Trait("Сила",            Trait.TraitType.ATTACK),
        new Trait("Мощь",            Trait.TraitType.ATTACK),
        new Trait("Могущество",      Trait.TraitType.ATTACK),
        new Trait("Божественная сила", Trait.TraitType.ATTACK)
    );

    public static final List<Trait> DEFENSE_TRAITS = List.of(
        new Trait("Тяжелые кости",   Trait.TraitType.DEFENSE),
        new Trait("Каменная кожа",   Trait.TraitType.DEFENSE),
        new Trait("Чешуйчатая броня", Trait.TraitType.DEFENSE),
        new Trait("Святая Аура",     Trait.TraitType.DEFENSE)
    );

    /** Следующая доступная атакующая черта по количеству уже изученных */
    public static Trait nextAttackTrait(int numAtkUpgrades) {
        int idx = Math.min(numAtkUpgrades, ATTACK_TRAITS.size() - 1);
        return ATTACK_TRAITS.get(idx);
    }

    /** Следующая доступная защитная черта по количеству уже изученных */
    public static Trait nextDefenseTrait(int numDefUpgrades) {
        int idx = Math.min(numDefUpgrades, DEFENSE_TRAITS.size() - 1);
        return DEFENSE_TRAITS.get(idx);
    }
}
