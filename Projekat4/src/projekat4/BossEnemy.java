package projekat4;

public class BossEnemy extends Enemy {

    public BossEnemy(int x, int y, String type, int damage, int health) {
        super(x, y, type, damage, health);
    }

    @Override
    public int getEffectiveDamage() {
        return getDamage() * 2;
    }

    @Override
    public String toString() {
        RectangleCollider collider = (RectangleCollider) getCollider();
        return String.format("BossEnemy[%s] @ (%d,%d) %dx%d DMG=%dx2 HP=%d",
                getType(),
                getX(),
                getY(),
                collider.getSirina(),
                collider.getVisina(),
                getDamage(),
                getHealth());
    }
}
