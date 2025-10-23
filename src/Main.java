public class Main {
    public static void main(String[] args) {

        DifficultyStrategy easy = new EasyDifficulty();
        DifficultyStrategy medium = new MediumDifficulty();
        DifficultyStrategy hard = new HardDifficulty();


        GameDifficultyContext gameContext = new GameDifficultyContext(easy);


        System.out.println("Choosing Easy Difficulty:");
        gameContext.executeDifficulty();


        System.out.println("\nChoosing Medium Difficulty:");
        gameContext.setDifficulty(medium);
        gameContext.executeDifficulty();

        // Меняем стратегию на сложную
        System.out.println("\nChoosing Hard Difficulty:");
        gameContext.setDifficulty(hard);
        gameContext.executeDifficulty();
    }
}
