package projekat4;

public class Player extends GameObject {

    private String name;
    private int health;

    public Player(int x, int y, String name, int health) {
        super(x, y, new RectangleCollider(x, y, 32, 32));
        setName(name);
        setHealth(health);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null) name = "";
        name = name.trim().replaceAll("\\s+", " ");

        String[] words = name.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (!w.isEmpty()) {
                sb.append(Character.toUpperCase(w.charAt(0)));
                if (w.length() > 1) sb.append(w.substring(1).toLowerCase());
                sb.append(" ");
            }
        }
        name = sb.toString().trim();

        if (name.isEmpty()) {
            throw new IllegalArgumentException("Ime igraca ne smije biti prazno.");
        }

        this.name = name;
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
    public String getDisplayName() {
        return name;
    }

    @Override
    public String toString() {
        RectangleCollider collider = (RectangleCollider) getCollider();
        return String.format("Player[%s] @ (%d,%d) %dx%d HP=%d",
                name,
                getX(),
                getY(),
                collider.getSirina(),
                collider.getVisina(),
                health);
    }
}
