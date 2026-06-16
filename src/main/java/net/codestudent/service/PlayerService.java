package net.codestudent.service;

import net.codestudent.data.TraitData;
import net.codestudent.model.Item;
import net.codestudent.model.Player;
import net.codestudent.model.Trait;
import net.codestudent.ui.ConsoleUI;

/**
 * Вся логика, связанная с прокачкой игрока.
 * Отделена от Player (данные) и UI.
 */
public class PlayerService {

    /**
     * Позволяет игроку выбрать атакующую или защитную черту.
     */
    public static void chooseTrait(Player player)
    {
        Trait atkTrait = TraitData.nextAttackTrait(player.numAtkUpgrades);
        Trait defTrait = TraitData.nextDefenseTrait(player.numDefUpgrades);

        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("Выберите черту");
        ConsoleUI.println("(1) " + atkTrait.name + " [Атака]");
        ConsoleUI.println("(2) " + defTrait.name + " [Защита]");

        int input = ConsoleUI.readChoice("-> ", 2);
        ConsoleUI.clearScreen();

        Trait chosen = (input == 1) ? atkTrait : defTrait;
        player.addTrait(chosen);

        ConsoleUI.printHeading("Вы выбрали: " + chosen.name);
        ConsoleUI.waitForInput();
    }

    /**
     * Отдых — восстанавливает часть HP.
     */
    public static void takeRest(Player player)
    {
        ConsoleUI.clearScreen();
        if (player.getRestsLeft() < 1) {
            ConsoleUI.printHeading("У вас не осталось возможностей отдохнуть.");
            ConsoleUI.waitForInput();
            return;
        }

        ConsoleUI.printHeading("Хотите отдохнуть? (Осталось отдыхов: " + player.getRestsLeft() + ")");
        ConsoleUI.println("(1) Да\n(2) Нет, продолжить");
        int input = ConsoleUI.readChoice("-> ", 2);

        if (input == 1) {
            if (player.hp >= player.maxHp) {
                ConsoleUI.clearScreen();
                ConsoleUI.println("Вы полностью здоровы — отдых не нужен.");
            } else {
                int restored = (int) (Math.random() * (player.xp / 4.0 + 1) + 10);
                player.heal(restored);
                player.setRestsLeft(player.getRestsLeft() - 1);
                ConsoleUI.clearScreen();
                ConsoleUI.println("Вы отдохнули и восстановили " + restored + " HP.");
                ConsoleUI.println("Здоровье: " + player.hp + "/" + player.maxHp);
            }
        }
    }

    /**
     * Магазин странствующего торговца.
     */
    public static void visitShop(Player player)
    {
        ConsoleUI.clearScreen();
        int price = (int) (Math.random() * (10 + player.countPotions() * 3) + 10 + player.countPotions());

        ConsoleUI.printHeading("Вы встречаете загадочного торговца!");
        ConsoleUI.println("Он предлагает вам:");
        ConsoleUI.println("  — Волшебное зелье: " + price + " золота");
        ConsoleUI.printSeparator(20);
        ConsoleUI.println("(1) Купить\n(2) Нет, спасибо");

        int input = ConsoleUI.readChoice("-> ", 2);
        if (input == 1) {
            ConsoleUI.clearScreen();
            if (player.getGold() >= price) {
                player.setGold(player.getGold() - price);
                player.addItem(new Item("Волшебное зелье", Item.ItemType.POTION, price, player.maxHp));
                ConsoleUI.printHeading("Вы купили волшебное зелье за " + price + " золота.");
            } else {
                ConsoleUI.printHeading("Недостаточно золота для покупки.");
            }
            ConsoleUI.waitForInput();
        }
    }

    /** Публичная версия printSeparator для использования внутри сервиса */
    private static void printSeparator(int n) {
        ConsoleUI.printSeparator(n);
    }
}
