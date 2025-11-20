package projekat4;

public class CircleCollider implements Collidable {

    private int centerX;
    private int centerY;
    private int poluprecnik;

    public CircleCollider(int centerX, int centerY, int poluprecnik) {
        if (poluprecnik <= 0) {
            throw new IllegalArgumentException("Poluprečnik mora biti veći od nule.");
        }
        this.centerX = centerX;
        this.centerY = centerY;
        this.poluprecnik = poluprecnik;
    }

    public int getCenterX() { return centerX; }
    public int getCenterY() { return centerY; }
    public int getRadius() { return poluprecnik; }

    @Override
    public boolean intersects(Collidable other) {

        if (other instanceof CircleCollider) {
            CircleCollider c = (CircleCollider) other;

            int dx = this.centerX - c.centerX;
            int dy = this.centerY - c.centerY;
            int distanceSq = dx * dx + dy * dy;
            int radiusSum = this.poluprecnik + c.poluprecnik;

            return distanceSq <= radiusSum * radiusSum;
        }

        if (other instanceof RectangleCollider) {
            RectangleCollider r = (RectangleCollider) other;

            // Najbliža tačka
            int closestX = clamp(centerX, r.getX(), r.getX() + r.getSirina());
            int closestY = clamp(centerY, r.getY(), r.getY() + r.getVisina());

            int dx = centerX - closestX;
            int dy = centerY - closestY;

            return dx * dx + dy * dy <= poluprecnik * poluprecnik;
        }

        return false;
    }

    private int clamp(int value, int min, int max) {
        if (value < min) return min;
        if (value > max) return max;
        return value;
    }
}
