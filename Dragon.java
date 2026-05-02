public class Dragon extends Monster {

    // atribut tambahan khusus Dragon
    private int fireDamage;

    // Constructor Dragon memanggil constructor Monster menggunakan super()
    public Dragon(String name, int baseHp, int fireDamage) {

        super(name, baseHp);
        this.fireDamage = fireDamage;
    }

    // Override method monsterSound
    @Override
    public void monsterSound() {

        System.out.println("ROOAAR! Naga menyemburkan api!");
    }
}