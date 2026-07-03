public class Zone {
    int id;
    String resource;
    int damage;

    Zone(int id, String resource) {
        this.id = id;
        this.resource = resource;
        this.damage = 0;
    }

    void increaseDamage(int amount) {
        damage += amount;
        if (damage > 100) damage = 100;
    }

    boolean isDestroyed() {
        return damage > 50;
    }
}