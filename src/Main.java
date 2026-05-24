public class Main {
    public static void main(String[] args) {

        // ==============================
        //          RPG SYSTEM
        // ==============================

        // ===== WEAPONS =====
        Weapon sword = new Weapon("Dragon Sword", 35);
        Weapon staff = new Weapon("Ancient Staff", 50);
        Weapon bow = new Weapon("Elven Bow", 28);

        // ===== INVENTORIES =====
        Inventory warriorInventory = new Inventory(500, 3);
        Inventory mageInventory = new Inventory(1200, 10);
        Inventory archerInventory = new Inventory(750, 5);

        // ===== CHARACTERS =====
        Warrior bryan = new Warrior(
                "Bryan",
                15,
                250,
                sword,
                warriorInventory
        );

        Mage merlin = new Mage(
                "Merlin",
                20,
                180,
                staff,
                mageInventory
        );

        Archer legolas = new Archer(
                "Legolas",
                18,
                200,
                bow,
                archerInventory
        );

        // ===== MISSIONS =====
        Mission dragonMission = new Mission(
                "Defeat the Dragon",
                100,
                5000
        );

        Mission goblinMission = new Mission(
                "Goblin Cave",
                40,
                1200
        );

        Mission castleMission = new Mission(
                "Protect the Castle",
                70,
                3000
        );

        // ===== ACCEPTING MISSIONS =====
        bryan.acceptMission(dragonMission);
        bryan.acceptMission(castleMission);

        merlin.acceptMission(dragonMission);

        legolas.acceptMission(goblinMission);
        legolas.acceptMission(castleMission);

        // ==============================
        //       CHARACTER INFO
        // ==============================

        System.out.println("\n==============================");
        System.out.println("         WARRIOR");
        System.out.println("==============================");

        bryan.showInfo();
        System.out.println();
        bryan.attack();
        System.out.println();
        bryan.showMissions();

        // ==============================

        System.out.println("\n==============================");
        System.out.println("           MAGE");
        System.out.println("==============================");

        merlin.showInfo();
        System.out.println();
        merlin.attack();
        System.out.println();
        merlin.showMissions();

        // ==============================

        System.out.println("\n==============================");
        System.out.println("          ARCHER");
        System.out.println("==============================");

        legolas.showInfo();
        System.out.println();
        legolas.attack();
        System.out.println();
        legolas.showMissions();

        // ==============================
        //          END SYSTEM
        // ==============================

    }
}