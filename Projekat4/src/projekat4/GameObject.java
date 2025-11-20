package projekat4;

public abstract class GameObject {

    private int x;
    private int y;
    private Collidable collider;

    public GameObject(int x, int y, Collidable collider) {
        if (collider == null) {
            throw new IllegalArgumentException("Collider ne moze biti null.");
        }
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Koordinate ne mogu biti negativne.");
        }

        this.x = x;
        this.y = y;
        this.collider = collider;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        if (x < 0) {
            throw new IllegalArgumentException("X ne moze biti negativan.");
        }
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        if (y < 0) {
            throw new IllegalArgumentException("Y ne moze biti negativan.");
        }
        this.y = y;
    }

    public Collidable getCollider() {
        return collider;
    }

    public void setCollider(Collidable collider) {
        if (collider == null) {
            throw new IllegalArgumentException("Collider ne može biti null.");
        }
        this.collider = collider;
    }

    public boolean intersects(GameObject other) {
        if (other == null) return false;
        return this.collider.intersects(other.collider);
    }

    public abstract String getDisplayName();

    @Override
    public String toString() {
        return "GameObject at (" + x + ", " + y + ")";
    }
}
