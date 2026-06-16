package net.codestudent.story;

import net.codestudent.model.Player;
import net.codestudent.ui.ConsoleUI;

/**
 * Текстовые вставки сюжета.
 * Только вывод — никакой логики.
 *
 * Методы вызываются по имени через ActDefinition.introMethod / outroMethod.
 * Чтобы добавить новый акт — просто добавь два метода сюда и укажи их имена в ActRegistry.
 */
public class Story {

    public static void printIntro()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("ИСТОРИЯ");
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Вы последний выживший после нападения приспешников злого императора на вашу деревню.");
        ConsoleUI.println("Все — друзья, родные, соседи — мертвы. Вы стоите среди пылающих руин некогда красивого дома.");
        ConsoleUI.println("Одно желание ведёт вас вперёд: месть. Вы начинаете путь к замку Злого Императора.");
        ConsoleUI.waitForInput();
    }

    public static void printFirstActIntro()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("АКТ I — ВСТУПЛЕНИЕ");
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Вы пересекаете ближайший лес, направляясь к Вечным горам.");
        ConsoleUI.println("Говорят, оттуда ещё никто не возвращался живым.");
        ConsoleUI.println("\nПосле долгого дня ходьбы вы наконец достигаете подножия гор.");
        ConsoleUI.println("Слухи вас не пугают. Вы начинаете восхождение.");
        ConsoleUI.waitForInput();
    }

    public static void printFirstActOutro()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("АКТ I — ЗАВЕРШЕНИЕ");
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Вы сделали это! Вы пересекли Вечные горы и остались живы.");
        ConsoleUI.println("Спускаясь с последнего перевала, вы чувствуете твёрдую землю под ногами.");
        ConsoleUI.println("\nОпыт сражений сделал вас сильнее. Вы изучаете новую черту!");
        ConsoleUI.waitForInput();
    }

    public static void printSecondActIntro()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("АКТ II — ВСТУПЛЕНИЕ");
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Вы вступаете в Призрачные Линии — некогда густонаселённую сельскую местность.");
        ConsoleUI.println("По пути вы собрали немного золота с побеждённых монстров.");
        ConsoleUI.println("Говорят, странствующий торговец иногда бродит по этим краям.");
        ConsoleUI.println("До замка уже недалеко, но сначала придётся пересечь эти проклятые земли...");
        ConsoleUI.waitForInput();
    }

    public static void printSecondActOutro()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("АКТ II — ЗАВЕРШЕНИЕ");
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Вы пересекли Призрачные Линии и всё ещё живы!");
        ConsoleUI.println("Замок Злого Императора уже виднеется на горизонте.");
        ConsoleUI.println("Вы знаете, что там будет не до отдыха, и делаете последнюю остановку.");
        ConsoleUI.println("\nВсё пережитое закалило вас. Вы изучаете новую черту!");
        ConsoleUI.waitForInput();
    }

    public static void printThirdActIntro()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("АКТ III — ВСТУПЛЕНИЕ");
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Перед вами возвышается огромный чёрный замок.");
        ConsoleUI.println("Стоя у ворот, вы понимаете: пути назад нет.");
        ConsoleUI.println("Вы переодеваетесь наёмником и входите внутрь.");
        ConsoleUI.println("Времени мало. Остаётся только сражаться и молиться о победе...");
        ConsoleUI.waitForInput();
    }

    public static void printThirdActOutro()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("АКТ III — ЗАВЕРШЕНИЕ");
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Вы победили всех приспешников Злого Императора.");
        ConsoleUI.println("Стоя перед дверью в тронный зал, вы чувствуете: момент настал.");
        ConsoleUI.println("Вы вспоминаете о своих близких и черпаете силу в этой памяти.");
        ConsoleUI.println("Последняя черта — и вы готовы встретить императора.");
        ConsoleUI.waitForInput();
    }

    public static void printForthActIntro()
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("АКТ IV — ФИНАЛ");
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Вы входите в тронный зал Злого Императора.");
        ConsoleUI.println("Его взгляд полон тьмы. Вы чувствуете холод вокруг себя.");
        ConsoleUI.println("Он достаёт Священный меч тьмы — самое могущественное оружие, известное человечеству.");
        ConsoleUI.println("Бороться. Победить. Это единственное, что осталось.");
        ConsoleUI.waitForInput();
    }

    public static void printEnd(Player player)
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Поздравляю, " + player.name + "!");
        ConsoleUI.println("Вы победили Злого Императора и спасли мир!");
        ConsoleUI.printSeparator(30);
        ConsoleUI.println("Игру разработал Артём.");
        ConsoleUI.println("Надеюсь, вам понравилось!");
    }

    public static void printDeath(Player player)
    {
        ConsoleUI.clearScreen();
        ConsoleUI.printHeading("Вы погибли...");
        ConsoleUI.println("Вы заработали " + player.xp + " XP в своём путешествии.");
        ConsoleUI.println("Попробуйте ещё раз и зайдите дальше!");
        ConsoleUI.println("\nСпасибо, что играли. Надеюсь, вам понравилось :)");
    }

    /** Диспетчер: вызывает метод по имени из ActDefinition */
    public static void callByName(String methodName, Player player)
    {
        if (methodName == null) return;
        try {
            Story.class.getMethod(methodName).invoke(null);
        } catch (NoSuchMethodException e) {
            // Метод принимает Player — пробуем с аргументом
            try {
                Story.class.getMethod(methodName, Player.class).invoke(null, player);
            } catch (Exception ex) {
                System.err.println("[Story] Не найден метод: " + methodName);
            }
        } catch (Exception e) {
            System.err.println("[Story] Ошибка вызова " + methodName + ": " + e.getMessage());
        }
    }
}
