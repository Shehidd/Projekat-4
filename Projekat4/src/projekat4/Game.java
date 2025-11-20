package projekat4;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private Player player;
    private ArrayList<Enemy> enemies;
    private ArrayList<String> eventLog;

    public Game(Player player) {
        if (player == null) throw new IllegalArgumentException("Player ne smije biti null.");
        this.player = player;
        this.enemies = new ArrayList<>();
        this.eventLog = new ArrayList<>();
    }

    public Player getPlayer() {
        return player;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<String> getEventLog() {
        return eventLog;
    }

    public boolean checkCollision(Player p, Enemy e) {
        if (p == null || e == null) {
            throw new IllegalArgumentException("Player i Enemy ne smiju biti null.");
        }
        return p.intersects(e);
    }

    public void decreaseHealth(Player p, Enemy e) {
        if (p == null || e == null) {
            throw new IllegalArgumentException("Player i Enemy ne smiju biti null.");
        }

        int damage = e.getEffectiveDamage();
        int oldHealth = p.getHealth();
        int newHealth = Math.max(0, oldHealth - damage);
        p.setHealth(newHealth);

        eventLog.add(String.format("HIT: %s by %s for %d -> HP %d -> %d",
                p.getName(), e.getType(), damage, oldHealth, newHealth));
    }

    public void addEnemy(Enemy e) {
        if (e == null) {
            throw new IllegalArgumentException("Enemy ne smije biti null.");
        }
        enemies.add(e);
        eventLog.add(String.format("ADD: Enemy %s added at (%d,%d)", e.getType(), e.getX(), e.getY()));
    }

    public List<Enemy> findByType(String query) {
        List<Enemy> result = new ArrayList<>();
        if (query == null) return result;
        String q = query.toLowerCase();
        for (Enemy e : enemies) {
            if (e.getType().toLowerCase().contains(q)) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Enemy> collidingWithPlayer() {
        List<Enemy> colliding = new ArrayList<>();
        for (Enemy e : enemies) {
            if (checkCollision(player, e)) {
                colliding.add(e);
            }
        }
        return colliding;
    }

    public void resolveCollisions() {
        for (Enemy e : enemies) {
            if (checkCollision(player, e)) {
                decreaseHealth(player, e);
            }
        }
    }

    public static Enemy parseEnemy(String line) {
        if (line == null || line.isEmpty()) {
            throw new IllegalArgumentException("Linija ne smije biti prazna.");
        }

        try {
            String[] parts = line.split(";");
            if (parts.length != 5) {
                throw new IllegalArgumentException("Neispravan format linije: " + line);
            }

            String type = parts[0].trim();
            String[] coords = parts[1].split(",");
            if (coords.length != 2) throw new IllegalArgumentException("Neispravan format koordinata.");

            int x = Integer.parseInt(coords[0].trim());
            int y = Integer.parseInt(coords[1].trim());

            String[] size = parts[2].split("x");
            if (size.length != 2) throw new IllegalArgumentException("Neispravan format dimenzija.");
            int sirina = Integer.parseInt(size[0].trim());
            int visina = Integer.parseInt(size[1].trim());

            int damage = Integer.parseInt(parts[3].trim());
            String enemyType = parts[4].trim().toLowerCase();

            Enemy e;
            if (enemyType.equals("boss")) {
                e = new BossEnemy(x, y, type, damage, visina); // koristimo height kao health
            } else {
                e = new MeleeEnemy(x, y, type, damage, visina);
            }
            return e;

        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Neispravan broj u liniji: " + line);
        }
    }
}
