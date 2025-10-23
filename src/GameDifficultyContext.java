
public class GameDifficultyContext {
    private DifficultyStrategy difficultyStrategy;

    public GameDifficultyContext(DifficultyStrategy strategy) {
        this.difficultyStrategy = strategy;
    }

    public void setDifficulty(DifficultyStrategy strategy) {
        this.difficultyStrategy = strategy;
    }

    public void executeDifficulty() {
        difficultyStrategy.adjustDifficulty();
    }
}
