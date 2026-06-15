# Эпоха Злого Императора — Архитектура проекта

## Структура пакетов

```
net.codestudent/
│
├── Main.java                    ← Точка входа, только инициализация
│
├── engine/
│   ├── GameEngine.java          ← Главный оркестратор, координирует всё
│   └── GameState.java           ← Весь изменяемый стейт игры в одном месте
│
├── model/                       ← Чистые данные, никакого UI и логики
│   ├── Character.java           ← Абстрактный базовый класс
│   ├── Player.java
│   ├── Enemy.java
│   ├── Item.java
│   ├── Trait.java
│   └── BattleResult.java        ← Value object результата боя
│
├── data/                        ← Константы и описания контента
│   ├── ActRegistry.java         ← ВСЕ акты в одном месте ← читай сюда
│   ├── ActDefinition.java       ← Описание одного акта
│   ├── TraitData.java           ← Все черты персонажа
│   └── ZoneData.java            ← Названия зон
│
├── service/                     ← Игровая логика, без UI
│   ├── BattleService.java       ← Логика боя
│   ├── PlayerService.java       ← Прокачка, отдых, магазин
│   └── EnemyFactory.java        ← Создание врагов
│
├── ui/                          ← Весь вывод в консоль
│   ├── ConsoleUI.java           ← Низкоуровневый ввод/вывод
│   ├── MenuUI.java              ← Главное меню, инфо о персонаже
│   └── BattleUI.java            ← Отображение боя
│
└── story/
    └── Story.java               ← Сюжетные тексты
```

## Принципы архитектуры

### Разделение ответственностей (SoC)
- **model/** — только данные, никогда не знает о UI
- **service/** — только логика, получает модели, возвращает модели
- **ui/** — только отображение, ничего не вычисляет
- **engine/** — координирует, но не делает сам ничего

### Открыт для расширения, закрыт для изменений (OCP)
Хочешь добавить новый акт?
1. Добавь объект `ActDefinition` в `ActRegistry.java` — и всё.
   Никакие другие файлы менять не нужно.

Хочешь добавить нового врага?
1. Добавь имя в массив `enemyNames` нужного акта в `ActRegistry`.

Хочешь добавить новую черту?
1. Добавь `Trait` в `TraitData.java`.

### Готовность к GUI
Весь вывод сосредоточен в `ui/`. Когда захочешь добавить JavaFX/Swing:
1. Создай интерфейс `IGameUI`
2. Реализуй `ConsoleUI implements IGameUI` (уже готово)
3. Реализуй `JavaFxUI implements IGameUI`
4. Передай нужную реализацию в `GameEngine` через конструктор

### Сохранение игры (в будущем)
`GameState` содержит весь изменяемый стейт. Для сохранения достаточно
сериализовать этот один объект (JSON/Java Serialization).

## Как запустить

```bash
# Компиляция
find src -name "*.java" > sources.txt
javac -d out @sources.txt

# Запуск
java -cp out net.codestudent.Main
```

## Как добавить новый акт (пример)

```java
// В ActRegistry.java, в список ACTS:
new ActDefinition(
    5,                              // Номер акта
    4,                              // ID зоны (добавь в ZoneData)
    350,                            // Порог XP для перехода
    new String[]{ "Дракон" },       // Враги
    new int[]{ 25 },                // Их уровни
    new ActDefinition.EncounterType[]{ BATTLE, BATTLE, REST },
    "printFifthActIntro",           // Метод в Story.java
    "printFifthActOutro",
    true,
    true,
    new Trait("Драконья чешуя", Trait.TraitType.DEFENSE)
)
```

Затем добавь `printFifthActIntro()` и `printFifthActOutro()` в `Story.java` — готово!
