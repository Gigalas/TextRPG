package net.codestudent.service;

import net.codestudent.data.ActDefinition;
import net.codestudent.model.Enemy;

/**
 * Фабрика для создания врагов текущего акта.
 * Изолирует логику создания врагов от GameEngine.
 */
public class EnemyFactory {

    public static Enemy createRandom(ActDefinition act, int playerXp)
    {
        int idx = (int) (Math.random() * act.enemyNames.length);
        return new Enemy(act.enemyNames[idx], playerXp, act.enemyLevels[idx]);
    }

    /** Финальный босс — всегда первый (и единственный) в массиве акта */
    public static Enemy createBoss(ActDefinition act, int playerXp)
    {
        return new Enemy(act.enemyNames[0], playerXp, act.enemyLevels[0]);
    }
}
