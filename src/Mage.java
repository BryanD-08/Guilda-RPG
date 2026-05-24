public class Mage extends Character{
    Mage(String name, int level, int life, Weapon weapon, Inventory inventory){
        super(name, level, life, weapon, inventory);
    }

    @Override
    void attack() {
        System.out.println("The Mage attacked");
        System.out.println("He dealt " + weapon.damage + " damage");
    }
}
