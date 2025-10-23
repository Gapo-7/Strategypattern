public class EasyDifficulty implements DifficultyStrategy {
    @Override
    public void adjustDifficulty() {
        System.out.println("Enemies are slow and less aggressive.");
    }
}
