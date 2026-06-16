package net.codestudent.engine;

import net.codestudent.data.ActDefinition;
import net.codestudent.model.*;
import net.codestudent.service.*;
import net.codestudent.story.Story;
import net.codestudent.ui.*;

/**
 * Главный оркестратор игры.
 *
 * Этот класс только координирует — не содержит ни UI-кода, ни формул.
 * Каждая ответственность делегирована отдельному классу:
 *   - Данные → model/, data/
 *   - Логика → service/
 *   - Отображение → ui/, story/
 *   - Стейт → GameState
 */
public class GameEngine {

    private final GameState state;

    public GameEngine(GameState state) {
        this.state = state;
    }

    // ─── Главный игровой цикл ───────────────────────────────────────────────────

    public void run()
    {
        while (state.isRunning()) {
            MenuUI.printMainMenu(state.getCurrentAct().zoneId);
            int choice = ConsoleUI.readChoice("-> ", 4);
            handleMenuChoice(choice);
        }
    }

    private void handleMenuChoice(int choice)
    {
        switch (choice) {
            case 1 -> continueJourney();
            case 2 -> MenuUI.printCharacterInfo(state.getPlayer(), state.getCurrentActNum(), getXpToNext());
            case 3 -> MenuUI.printInventory(state.getPlayer());
            case 4 -> state.setRunning(false);
        }
    }

    // ─── Путешествие ────────────────────────────────────────────────────────────

    private void continueJourney()
    {
        // Сначала проверяем, не надо ли перейти в следующий акт
        if (state.shouldAdvanceAct()) {
            transitionToNextAct();
            return;
        }

        ActDefinition act = state.getCurrentAct();

        if (state.isLastAct()) {
            runFinalBoss();
        } else {
            runRandomEncounter(act);
        }
    }

    // ─── Переход между актами ───────────────────────────────────────────────────

    private void transitionToNextAct()
    {
        ActDefinition current = state.getCurrentAct();
        Player player = state.getPlayer();

        // Outro текущего акта
        Story.callByName(current.outroMethod, player);

        // Полное восстановление HP, если акт это предусматривает
        if (current.fullHealOnEnd) {
            player.heal(player.maxHp);
        }

        // Выбор черты как награды за прохождение акта
        if (current.rewardTrait != null) {
            PlayerService.chooseTrait(player);
        }

        // Переходим в следующий акт
        state.advanceAct();
        ActDefinition next = state.getCurrentAct();

        // Intro следующего акта
        Story.callByName(next.introMethod, player);
    }

    // ─── Встречи ────────────────────────────────────────────────────────────────

    private void runRandomEncounter(ActDefinition act)
    {
        int idx = (int) (Math.random() * act.encounterPool.length);
        ActDefinition.EncounterType type = act.encounterPool[idx];

        switch (type) {
            case BATTLE -> runBattle(act, false);
            case REST   -> PlayerService.takeRest(state.getPlayer());
            case SHOP   -> PlayerService.visitShop(state.getPlayer());
        }
    }

    private void runFinalBoss()
    {
        ActDefinition act = state.getCurrentAct();
        Enemy boss = EnemyFactory.createBoss(act, state.getPlayer().xp);
        runBattle(act, false); // canFlee = false для финального акта всегда
    }

    // ─── Бой ────────────────────────────────────────────────────────────────────

    private void runBattle(ActDefinition act, boolean isBoss)
    {
        Player player = state.getPlayer();
        Enemy enemy   = isBoss
                ? EnemyFactory.createBoss(act, player.xp)
                : EnemyFactory.createRandom(act, player.xp);

        BattleResult result = BattleService.runBattle(player, enemy, act.canFlee);
        BattleUI.printBattleResult(result, enemy.name);

        switch (result.outcome) {
            case PLAYER_WIN -> handleVictory(player, enemy, result);
            case PLAYER_DIED -> handleDeath();
            case PLAYER_FLED -> { /* Ничего не делаем — игрок просто убежал */ }
        }
    }

    private void handleVictory(Player player, Enemy enemy, BattleResult result)
    {
        // Начисляем награды
        player.xp += result.xpGained;
        player.setGold(player.getGold() + result.goldGained);
        if (result.gotExtraRest) {
            player.setRestsLeft(player.getRestsLeft() + 1);
        }

        // Проверяем повышение уровня
        if (state.shouldLevelUp()) {
            state.performLevelUp();
            ConsoleUI.printHeading("Поздравляю! Ваш уровень повышен до " + player.getLevel() + "!");
            ConsoleUI.waitForInput();
        }

        // Если финальный босс — конец игры
        if (state.isLastAct()) {
            Story.printEnd(player);
            state.setRunning(false);
        }
    }

    private void handleDeath()
    {
        Story.printDeath(state.getPlayer());
        state.setRunning(false);
    }

    // ─── Хелперы ────────────────────────────────────────────────────────────────

    private int getXpToNext()
    {
        // Небольшой трюк: храним порог в GameState, достаём через пересчёт
        // В реальной игре лучше вынести xpToNextLevel как публичный геттер GameState
        return (int) (10 * Math.pow(1.5, state.getPlayer().getLevel() - 1));
    }
}
