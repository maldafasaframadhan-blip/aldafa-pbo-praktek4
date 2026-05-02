public class Goblin extends Monster {

    // Constructor Goblin memanggil constructor Monster menggunakan super()
    public Goblin(String name, int baseHp) {

        super(name, baseHp);
    }

    // Override method monsterSound
    @Override
    public void monsterSound() {

        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}