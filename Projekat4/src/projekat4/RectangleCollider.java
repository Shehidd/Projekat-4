package projekat4;

public class RectangleCollider implements Collidable {

    private int x;
    private int y;
    private int sirina;
    private int visina;

    public RectangleCollider(int x, int y, int sirina, int visina) {
        if (sirina <= 0 || visina <= 0) {
            throw new IllegalArgumentException("Dimenzije pravougaonika moraju biti vece od nule.");
        }
        this.x = x;
        this.y = y;
        this.sirina = sirina;
        this.visina = visina;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getSirina() { return sirina; }
    public int getVisina() { return visina; }

    @Override
    public boolean intersects(Collidable other) {
        if (other instanceof RectangleCollider) {
            RectangleCollider r = (RectangleCollider) other;

            return this.x < r.x + r.sirina &&
                   this.x + this.sirina > r.x &&
                   this.y < r.y + r.visina &&
                   this.y + this.visina > r.y;
        }

        if (other instanceof CircleCollider) {
            return other.intersects(this);
        }

        return false;
    }
}
