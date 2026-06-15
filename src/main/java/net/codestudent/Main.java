package net.codestudent;

import net.codestudent.engine.GameEngine;
import net.codestudent.engine.GameState;
import net.codestudent.model.Player;
import net.codestudent.service.PlayerService;
import net.codestudent.story.Story;
import net.codestudent.ui.ConsoleUI;
import net.codestudent.ui.MenuUI;

/**
 * Точка входа.
 * Только инициализация — вся логика в GameEngine.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Экран заголовка
        MenuUI.printTitleScreen();

        // 2. Имя игрока
        String name = askPlayerName();

        // 3. Вступление к истории
        Story.printIntro();

        // 4. Создаём игрока и даём выбрать начальную черту
        Player player = new Player(name);
        PlayerService.chooseTrait(player);

        // 5. Вступление первого акта
        Story.printFirstActIntro();

        // 6. Запускаем движок
        GameState state  = new GameState(player);
        GameEngine engine = new GameEngine(state);
        engine.run();
    }

    private static String askPlayerName() {
        String name;
        boolean confirmed = false;
        do {
            ConsoleUI.clearScreen();
            ConsoleUI.printHeading("Как тебя зовут?");
            name = ConsoleUI.readString();

            ConsoleUI.clearScreen();
            ConsoleUI.printHeading("Твоё имя: " + name + "\nЭто верно?");
            ConsoleUI.println("(1) Да!");
            ConsoleUI.println("(2) Нет, хочу сменить.");
            int choice = ConsoleUI.readChoice("-> ", 2);
            if (choice == 1) confirmed = true;
        } while (!confirmed);
        return name;
    }
}
