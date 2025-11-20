package projekat4;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        Player player = new Player(10, 5, "peTar petrovic", 85);
        System.out.println("Player prije kolizija: " + player);

        Game game = new Game(player);

        MeleeEnemy enemy1 = new MeleeEnemy(12, 5, "Goblin", 20, 60);
        game.addEnemy(enemy1);

        String enemyString = "Orc;14,7;16x16;25;boss";
        Enemy enemy2 = Game.parseEnemy(enemyString);
        game.addEnemy(enemy2);

        System.out.println("\n--- Lista neprijatelja ---");
        for (Enemy e : game.getEnemies()) {
            System.out.println(e);
        }

        System.out.println("\n--- Neprijatelji koji sadrže 'gob' ---");
        List<Enemy> gobEnemies = game.findByType("gob");
        for (Enemy e : gobEnemies) {
            System.out.println(e);
        }

        System.out.println("\n--- Kolizije sa igracem ---");
        for (Enemy e : game.getEnemies()) {
            boolean collides = game.checkCollision(player, e);
            System.out.println(player.getName() + " collides with " + e.getType() + ": " + collides);
        }

        System.out.println("\nPlayer prije resolveCollisions(): " + player);

        game.resolveCollisions();

        System.out.println("Player poslije resolveCollisions(): " + player);

        System.out.println("\n--- Dnevnik dogadjaja ---");
        for (String log : game.getEventLog()) {
            System.out.println(log);
        }
    }
}
