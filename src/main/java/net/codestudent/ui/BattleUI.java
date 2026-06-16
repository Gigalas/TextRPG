package net.codestudent.ui;

import net.codestudent.model.BattleResult;
import net.codestudent.model.Enemy;
import net.codestudent.model.Player;

/**
 * Весь вывод, связанный с боём.
 * Сервис боя возвращает данные → BattleUI их отображает.
 */
public class BattleUI
{
    public static void printBattleStart(Enemy enemy)
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("Вы столкнулись с " + enemy.name + "! (Уровень " + enemy.getLevel() + ")");
        ConsoleUI.waitForInput();
    }

    public static void printBattleMenu(Player player, Enemy enemy)
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("⚔  БОЙ");
        ConsoleUI.println(player.name + "  HP: " + player.hp + "/" + player.maxHp
                + "  | Зелья: " + player.countPotions());
        ConsoleUI.printSeparator(30);
        ConsoleUI.println(enemy.name + "  HP: " + enemy.hp + "/" + enemy.maxHp);
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("(1) Атаковать");
        ConsoleUI.println("(2) Использовать зелье");
        ConsoleUI.println("(3) Убежать");
    }

    public static void printRoundResult(int dmgDealt, int dmgTaken, String enemyName)
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("Результат раунда");
        ConsoleUI.println("Вы нанесли " + dmgDealt + " урона " + enemyName + ".");
        ConsoleUI.printSeparator(15);
        ConsoleUI.println(enemyName + " нанёс вам " + dmgTaken + " урона.");
        ConsoleUI.waitForInput();
    }

    public static void printBattleResult(BattleResult result, String enemyName)
    {
        ConsoleUI.clearScreen();
        switch (result.outcome) {
            case PLAYER_WIN -> {
                ConsoleUI.printHeading("Вы победили " + enemyName + "!");
                ConsoleUI.println("Получено XP: +" + result.xpGained);
                if (result.goldGained > 0)
                    ConsoleUI.println("Получено золота: +" + result.goldGained);
                if (result.gotExtraRest)
                    ConsoleUI.println("Вы заслужили дополнительный отдых!");
            }
            case PLAYER_FLED ->
                ConsoleUI.printHeading("Вы убежали от " + enemyName + "!");
            case PLAYER_DIED ->
                ConsoleUI.printHeading("Вы пали в бою с " + enemyName + "...");
        }
        ConsoleUI.waitForInput();
    }

    public static void printPotionUsed(int newHp, int maxHp)
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("Вы выпили зелье и восстановили здоровье до " + newHp + "/" + maxHp + ".");
        ConsoleUI.waitForInput();
    }

    public static void printNoPotionAvailable()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("У вас нет зелий или здоровье уже полное.");
        ConsoleUI.waitForInput();
    }

    public static void printCannotFlee()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("ВЫ НЕ МОЖЕТЕ УБЕЖАТЬ ОТ ЗЛОГО ИМПЕРАТОРА!");
        ConsoleUI.waitForInput();
    }

    public static void printFleeFailure(int dmgTaken)
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("Вам не удалось сбежать!");
        ConsoleUI.println("В спешке вы получили " + dmgTaken + " урона.");
        ConsoleUI.waitForInput();
    }
}
