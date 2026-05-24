import java.util.ArrayList;

public class Mission {
    String missionName;
    int difficulty;
    int reward;
    ArrayList<Character> characters = new ArrayList<>();

    Mission(String missionName, int difficulty, int reward){
        this.missionName = missionName;
        this.difficulty = difficulty;
        this.reward = reward;
    }

    void acceptCharacter(Character character){
        characters.add(character);
    }

}
