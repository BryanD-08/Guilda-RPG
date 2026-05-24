import java.util.ArrayList;

public class Character {
    String name;
    int level;
    int life;
    Weapon weapon;
    Inventory inventory;
    ArrayList<Mission> missions = new ArrayList<>();

    Character(String name, int level, int life, Weapon weapon, Inventory inventory){
        this.name = name;
        this.level = level;
        this.life = life;
        this.weapon = weapon;
        this.inventory = inventory;
    }

    void showInfo(){
        System.out.println(
                "Name: " + name +
                "\nLevel: " + level +
                "\nLife: " + life +
                "\nWeapon: " + weapon.name +
                "\nInventory: " + "Gold - " + inventory.gold + " : Potion - " + inventory.numberOfPotions + " un"
        );
    }

    void attack(){
        System.out.println("Atacar");
    }

    void acceptMission(Mission mission){
        this.missions.add(mission);
        mission.acceptCharacter(this);
    }

    void showMissions(){
        System.out.println(name + " accepted:");

        for (Mission mission : missions) {
            System.out.println("  - " + mission.missionName);
        }
    }
}
