package net.codestudent.data;

/**
 * Названия зон.
 * Индексы зон соответствуют полю zoneId в ActDefinition.
 */
public class ZoneData {

    private static final String[] ZONES = {
        "Вечные горы",
        "Призрачные Линии",
        "Замок Злого Императора",
        "Тронный зал"
    };

    public static String getZoneName(int id)
    {
        if (id < 0 || id >= ZONES.length)
            return "Неизвестная зона";
        return ZONES[id];
    }
}
