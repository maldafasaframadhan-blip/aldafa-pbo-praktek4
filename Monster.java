public class Monster {

    // atribut protected
    protected String name;
    protected int baseHp;

    // Constructor untuk mengisi nama dan HP monster
    public Monster(String name, int baseHp) {

        this.name = name;
        this.baseHp = baseHp;
    }

    // method suara monster
    public void monsterSound() {

        System.out.println("Grooaarrr! Monster mendekat!");
    }
}