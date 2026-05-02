public class Main {

    public static void main(String[] args) {

        // Membuat objek Goblin
        Goblin goblin1 = new Goblin("Goblin Hijau", 100);

        // Membuat objek Dragon
        Dragon naga1 = new Dragon("Dragon Merah", 500, 200);

        // Memanggil suara Goblin
        goblin1.monsterSound();

        // Memanggil suara Dragon
        naga1.monsterSound();
    }
}