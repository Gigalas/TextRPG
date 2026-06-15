package net.codestudent.data;

import net.codestudent.model.Trait;
import java.util.List;

/**
 * Описание одного акта игры.
 * Все параметры акта в одном месте — добавить новый акт = добавить один объект в ActRegistry.
 */
public class ActDefinition {

    public enum EncounterType { BATTLE, REST, SHOP }

    public final int            actNumber;
    public final int            zoneId;
    public final int            xpThreshold;   // XP игрока для перехода в следующий акт
    public final String[]       enemyNames;
    public final int[]          enemyLevels;
    public final EncounterType[] encounterPool; // Из чего выбирается случайная встреча
    public final String         introMethod;   // Имя метода Story для вступления
    public final String         outroMethod;   // Имя метода Story для завершения
    public final boolean        canFlee;       // Можно ли убежать в этом акте
    public final boolean        fullHealOnEnd; // Восстановить HP при завершении акта
    public final Trait          rewardTrait;   // null = нет награды чертой

    public ActDefinition(
            int actNumber,
            int zoneId,
            int xpThreshold,
            String[] enemyNames,
            int[] enemyLevels,
            EncounterType[] encounterPool,
            String introMethod,
            String outroMethod,
            boolean canFlee,
            boolean fullHealOnEnd,
            Trait rewardTrait
    ) {
        this.actNumber     = actNumber;
        this.zoneId        = zoneId;
        this.xpThreshold   = xpThreshold;
        this.enemyNames    = enemyNames;
        this.enemyLevels   = enemyLevels;
        this.encounterPool = encounterPool;
        this.introMethod   = introMethod;
        this.outroMethod   = outroMethod;
        this.canFlee       = canFlee;
        this.fullHealOnEnd = fullHealOnEnd;
        this.rewardTrait   = rewardTrait;
    }
}
