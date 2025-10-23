public class MediumDifficulty implements DifficultyStrategy {
    @Override
    public void adjustDifficulty() {
        System.out.println("Enemies have normal speed and aggression.");
    }
}
