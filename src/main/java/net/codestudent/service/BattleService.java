package net.codestudent.service;

import net.codestudent.model.*;
import net.codestudent.ui.BattleUI;

/**
 * Вся логика боя.
 * Получает данные → вычисляет → возвращает BattleResult.
 * Использует BattleUI только для отображения; сам ничего не решает визуально.
 */
public class BattleService {

    private static final double FLEE_CHANCE = 0.35;

    /**
     * Запускает полный бой между игроком и врагом.
     * @param canFlee разрешено ли убегать в текущем акте
     */
    public static BattleResult runBattle(Player player, Enemy enemy, boolean canFlee)
    {
        BattleUI.printBattleStart(enemy);

        while (player.isAlive() && enemy.isAlive()) {
            BattleUI.printBattleMenu(player, enemy);
            int choice = net.codestudent.ui.ConsoleUI.readChoice("-> ", 3);

            switch (choice) {
                case 1 -> {
                    // Атака
                    int dmgDealt = Math.max(0, player.attack() - enemy.defend());
                    int dmgTaken = enemy.attack() - player.defend();

                    // Если игрок хорошо защищается — усилить свою атаку немного
                    if (dmgTaken < 0) {
                        dmgDealt -= dmgTaken / 2;
                        dmgTaken = 0;
                    }
                    dmgDealt = Math.max(0, dmgDealt);

                    player.takeDamage(dmgTaken);
                    enemy.takeDamage(dmgDealt);

                    BattleUI.printRoundResult(dmgDealt, dmgTaken, enemy.name);

                    if (!player.isAlive()) return BattleResult.died();
                    if (!enemy.isAlive())  return buildVictory(player, enemy);
                }
                case 2 -> usePotion(player, enemy);
                case 3 -> {
                    BattleResult fleeResult = tryFlee(player, enemy, canFlee);
                    if (fleeResult != null) return fleeResult;
                }
            }
        }

        // Не должны сюда попасть, но на всякий случай
        return player.isAlive() ? buildVictory(player, enemy) : BattleResult.died();
    }

    // ─── Приватные хелперы ──────────────────────────────────────────────────────

    private static void usePotion(Player player, Enemy enemy)
    {
        if (player.countPotions() > 0 && player.hp < player.maxHp) {
            player.removeOnePotion();
            player.heal(player.maxHp); // Полное восстановление
            BattleUI.printPotionUsed(player.hp, player.maxHp);
        } else {
            BattleUI.printNoPotionAvailable();
        }
    }

    private static BattleResult tryFlee(Player player, Enemy enemy, boolean canFlee)
    {
        if (!canFlee) {
            BattleUI.printCannotFlee();
            return null; // Продолжаем бой
        }
        if (Math.random() < FLEE_CHANCE) {
            return BattleResult.fled();
        }
        // Неудачная попытка побега — враг бьёт
        int dmgTaken = enemy.attack();
        player.takeDamage(dmgTaken);
        BattleUI.printFleeFailure(dmgTaken);
        return player.isAlive() ? null : BattleResult.died();
    }

    private static BattleResult buildVictory(Player player, Enemy enemy)
    {
        int goldEarned    = (int) (Math.random() * enemy.xp);
        boolean extraRest = Math.random() < 0.225;
        return BattleResult.win(enemy.xp, goldEarned, extraRest);
    }
}
