package net.codestudent.data;

import net.codestudent.model.Trait;
import java.util.List;

/**
 * Реестр всех актов игры.
 *
 * Хочешь добавить новый акт? Просто добавь ещё один ActDefinition в список — больше ничего менять не нужно.
 * Хочешь изменить врагов или порог XP? Всё в одном месте.
 */
public class ActRegistry {

    private static final List<ActDefinition> ACTS = List.of(

        // ===== АКТ I — Вечные горы =====
        new ActDefinition(
            1,
            0,   // zoneId → "Вечные горы"
            50,  // Переход в акт 2 при XP >= 50
            new String[]{ "Огр", "Огр", "Гоблин", "Гоблин", "Каменный элементаль" },
            new int[]   { 1, 2, 3, 4, 5 },
            new ActDefinition.EncounterType[]{
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.REST
            },
            "printFirstActIntro",
            "printFirstActOutro",
            true,
            false,
            new Trait("Боевой закал", Trait.TraitType.ATTACK)
        ),

        // ===== АКТ II — Призрачные линии =====
        new ActDefinition(
            2,
            1,   // zoneId → "Призрачные Линии"
            120,
            new String[]{ "Злой наемник", "Гоблин", "Волчья стая",
                          "Приспешник Злого Императора", "Страшный незнакомец" },
            new int[]   { 6, 7, 8, 9, 10 },
            new ActDefinition.EncounterType[]{
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.REST,
                ActDefinition.EncounterType.SHOP
            },
            "printSecondActIntro",
            "printSecondActOutro",
            true,
            true,
            new Trait("Железная воля", Trait.TraitType.DEFENSE)
        ),

        // ===== АКТ III — Замок =====
        new ActDefinition(
            3,
            2,   // zoneId → "Замок Злого Императора"
            220,
            new String[]{ "Злой наемник", "Злой наемник",
                          "Приспешник Злого Императора", "Приспешник Злого Императора",
                          "Элитная стража" },
            new int[]   { 11, 12, 13, 14, 15 },
            new ActDefinition.EncounterType[]{
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.BATTLE,
                ActDefinition.EncounterType.REST
            },
            "printThirdActIntro",
            "printThirdActOutro",
            true,
            true,
            new Trait("Святая Аура", Trait.TraitType.DEFENSE)
        ),

        // ===== АКТ IV — Тронный зал (финальный босс) =====
        new ActDefinition(
            4,
            3,   // zoneId → "Тронный зал"
            Integer.MAX_VALUE, // Не заканчивается по XP
            new String[]{ "Злой Император" },
            new int[]   { 20 },
            new ActDefinition.EncounterType[]{
                ActDefinition.EncounterType.BATTLE
            },
            "printForthActIntro",
            null,   // нет outro — конец игры
            false,  // нельзя убежать от финального босса
            false,
            null    // нет черты в конце
        )
    );

    public static List<ActDefinition> getAll()
    {
        return ACTS;
    }

    public static ActDefinition getAct(int actNumber)
    {
        return ACTS.stream()
                .filter(a -> a.actNumber == actNumber)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Акт не найден: " + actNumber));
    }

    public static int getTotalActs()
    {
        return ACTS.size();
    }
}
