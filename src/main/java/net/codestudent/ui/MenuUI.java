package net.codestudent.ui;

import net.codestudent.data.ZoneData;
import net.codestudent.model.Item;
import net.codestudent.model.Player;
import net.codestudent.model.Trait;

/**
 * Отображение меню и информации о персонаже.
 * Ничего не знает об игровой логике — только рисует.
 */
public class MenuUI {

    public static void printTitleScreen() {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(40);
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("      ЭПОХА ЗЛОГО ИМПЕРАТОРА");
        ConsoleUI.println("          ТЕКСТОВАЯ РПГ");
        ConsoleUI.printSeparator(30);
        ConsoleUI.printSeparator(40);
        ConsoleUI.waitForInput();
    }

    public static void printMainMenu(int zoneId) {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("Место: " + ZoneData.getZoneName(zoneId));
        ConsoleUI.println("Выберите действие:");
        ConsoleUI.printSeparator(20);
        ConsoleUI.println("(1) Продолжить путешествие");
        ConsoleUI.println("(2) Информация о персонаже");
        ConsoleUI.println("(3) Инвентарь");
        ConsoleUI.println("(4) Выйти из игры");
    }

    public static void printCharacterInfo(Player player, int currentAct, int xpToNext)
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("ИНФОРМАЦИЯ О ПЕРСОНАЖЕ");
        ConsoleUI.println(player.name + "\t\tHP: " + player.hp + "/" + player.maxHp);
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Уровень: " + player.getLevel() + "\tXP: " + player.xp + "/" + xpToNext);
        ConsoleUI.println("Акт: " + currentAct);
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Золото: " + player.getGold());
        ConsoleUI.println("Зелья HP: " + player.countPotions());
        ConsoleUI.printSeparator(30);

        if (player.getTraits().isEmpty()) {
            ConsoleUI.println("Черты: нет");
        } else {
            ConsoleUI.println("Черты:");
            for (Trait t : player.getTraits()) {
                ConsoleUI.println("  • " + t);
            }
        }
        ConsoleUI.waitForInput();
    }

    public static void printInventory(Player player)
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("ИНВЕНТАРЬ");
        if (player.getInventory().isEmpty()) {
            ConsoleUI.println("Инвентарь пуст.");
        } else {
            for (Item item : player.getInventory()) {
                ConsoleUI.println("  • " + item);
            }
        }
        ConsoleUI.println("\nЗолото: " + player.getGold());
        ConsoleUI.waitForInput();
    }
}
