package net.codestudent.engine;

import net.codestudent.data.ActDefinition;
import net.codestudent.data.ActRegistry;
import net.codestudent.model.Player;

/**
 * Весь изменяемый стейт игры в одном месте.
 *
 * В будущем этот объект можно сериализовать для сохранения/загрузки игры.
 */
public class GameState {

    private Player        player;
    private int           currentActNumber = 1;
    private ActDefinition currentAct;
    private int           xpToNextLevel    = 10;
    private boolean       running          = true;

    public GameState(Player player) {
        this.player     = player;
        this.currentAct = ActRegistry.getAct(1);
    }

    // --- Игровой прогресс ---

    public boolean shouldAdvanceAct() {
        if (currentActNumber >= ActRegistry.getTotalActs()) return false;
        return player.xp >= currentAct.xpThreshold
                || player.getLevel() >= (currentActNumber * 5);
    }

    public void advanceAct() {
        currentActNumber++;
        currentAct = ActRegistry.getAct(currentActNumber);
    }

    public boolean isLastAct() {
        return currentActNumber == ActRegistry.getTotalActs();
    }

    // --- Система уровней ---

    public boolean shouldLevelUp() {
        return player.xp >= xpToNextLevel;
    }

    public void performLevelUp() {
        xpToNextLevel = (int) (xpToNextLevel * 1.5);
        player.setLevel(player.getLevel() + 1);
    }

    // --- Геттеры / сеттеры ---

    public Player        getPlayer()        { return player; }
    public ActDefinition getCurrentAct()    { return currentAct; }
    public int           getCurrentActNum() { return currentActNumber; }
    public boolean       isRunning()        { return running; }
    public void          setRunning(boolean r) { this.running = r; }
}
