package net.codestudent.model;

/**
 * Результат одного боя — неизменяемый объект данных.
 * BattleService создаёт его через статические фабричные методы.
 * UI его только читает и отображает.
 */
public class BattleResult {

    public enum Outcome
    {
        PLAYER_WIN,
        PLAYER_FLED,
        PLAYER_DIED
    }

    public final Outcome outcome;
    public final int xpGained;
    public final int goldGained;
    public final boolean gotExtraRest;

    private BattleResult(Outcome outcome, int xpGained, int goldGained, boolean gotExtraRest)
    {
        this.outcome      = outcome;
        this.xpGained     = xpGained;
        this.goldGained   = goldGained;
        this.gotExtraRest = gotExtraRest;
    }

    public static BattleResult win(int xpGained, int goldGained, boolean gotExtraRest)
    {
        return new BattleResult(Outcome.PLAYER_WIN, xpGained, goldGained, gotExtraRest);
    }

    public static BattleResult fled() {
        return new BattleResult(Outcome.PLAYER_FLED, 0, 0, false);
    }

    public static BattleResult died() {
        return new BattleResult(Outcome.PLAYER_DIED, 0, 0, false);
    }
}
