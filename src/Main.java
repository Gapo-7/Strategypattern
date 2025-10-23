public class Main {
    public static void main(String[] args) {
        // Создаём стратегии сложности
        DifficultyStrategy easy = new EasyDifficulty();
        DifficultyStrategy medium = new MediumDifficulty();
        DifficultyStrategy hard = new HardDifficulty();

        // Создаём контекст и устанавливаем стратегию
        GameDifficultyContext gameContext = new GameDifficultyContext(easy);

        // Игрок выбирает сложность игры
        System.out.println("Choosing Easy Difficulty:");
        gameContext.executeDifficulty();  // Применяем лёгкую сложность

        // Меняем стратегию на более сложную
        System.out.println("\nChoosing Medium Difficulty:");
        gameContext.setDifficulty(medium);
        gameContext.executeDifficulty();  // Применяем среднюю сложность

        // Меняем стратегию на сложную
        System.out.println("\nChoosing Hard Difficulty:");
        gameContext.setDifficulty(hard);
        gameContext.executeDifficulty();  // Применяем сложную сложность
    }
}
    