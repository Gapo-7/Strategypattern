// Контекст, который управляет стратегиями
public class GameDifficultyContext {
    private DifficultyStrategy difficultyStrategy;

    public GameDifficultyContext(DifficultyStrategy strategy) {
        this.difficultyStrategy = strategy;  // Установка начальной стратегии
    }

    public void setDifficulty(DifficultyStrategy strategy) {
        this.difficultyStrategy = strategy;  // Позволяет менять стратегию на лету
    }

    public void executeDifficulty() {
        difficultyStrategy.adjustDifficulty();  // Применение выбранной стратегии
    }
}
