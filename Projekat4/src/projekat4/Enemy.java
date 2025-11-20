package projekat4;

public class Enemy extends GameObject implements Attacker {

    private String type;
    private int damage;
    private int health;

    public Enemy(int x, int y, String type, int damage, int health) {
        super(x, y, new RectangleCollider(x, y, 16, 16));

        setType(type);
        setDamage(damage);
        setHealth(health);
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type == null) type = "";
        type = type.trim();
        if (type.isEmpty()) {
            throw new IllegalArgumentException("Tip neprijatelja ne smije biti prazan.");
        }
        this.type = type;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        if (damage < 0 || damage > 100) {
            throw new IllegalArgumentException("Damage mora biti između 0 i 100.");
        }
        this.damage = damage;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if (health < 0 || health > 100) {
            throw new IllegalArgumentException("Health mora biti između 0 i 100.");
        }
        this.health = health;
    }

    @Override
    public int getEffectiveDamage() {
        return damage;
    }

    @Override
    public String getDisplayName() {
        return type;
    }

    @Override
    public String toString() {
        RectangleCollider collider = (RectangleCollider) getCollider();
        return String.format("Enemy[%s] @ (%d,%d) %dx%d DMG=%d HP=%d",
                type,
                getX(),
                getY(),
                collider.getSirina(),
                collider.getVisina(),
                damage,
                health);
    }
}
