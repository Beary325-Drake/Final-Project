import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap; // For Location
import java.util.Map; // For Location
/**
 * Centry access point for loading and saving game data.
 * Each nested repository groups database operations for a related table or set
 * of tables. Implement the TO-DO repositories as those features are moved to
 * the database.
 */
public final class GameApi {
    private static final String DATABASE_URL = "jdbc:sqlite:game.db";

    private GameApi() {
    }

    /** Reads locations and their directed connections. */
    public static final class LocationRepository {
        private LocationRepository() {
        }

        public static Map<Integer, Location> loadWorld() throws SQLException {
    Map<Integer, Location> locations = new LinkedHashMap<>();

    try (Connection connection = DriverManager.getConnection(DATABASE_URL)) {
        // Pass 1: create all Location objects.
        String locationSql =
            "SELECT id, name, description FROM location ORDER BY id";

        try (PreparedStatement statement = connection.prepareStatement(locationSql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                int id = results.getInt("id");
                locations.put(id, new Location(
                    results.getString("name"),
                    results.getString("description")
                ));
            }
        }
         // Pass 2: connect the objects using directed database links.
        String linkSql =
            "SELECT from_location_id, to_location_id FROM locationconnection";

        try (PreparedStatement statement = connection.prepareStatement(linkSql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Location from = locations.get(results.getInt("from_location_id"));
                Location to = locations.get(results.getInt("to_location_id"));

                if (from == null || to == null) {
                    throw new SQLException("A location connection references an unknown location.");
                }

                from.addLocation(to);
            }
        }
    }
    // Pass 3: Load Creatures from DB
        CreatureTemplateRepository.loadInto(locations);
        return locations;
        }

    /** Reads skill definitions from the skill table. TODO*/ 
    public static final class SkillRepository {
        private SkillRepository() {
        }

        // TODO: Load skill definitions and map them to Skill objects.
    }

    /** Reads creature templates used to initialize encounters. */
    public static final class CreatureTemplateRepository {
        private CreatureTemplateRepository() {
        }
        public static void loadInto(Map<Integer, Location> locations)
            throws SQLException {
        String sql =
            "SELECT rarity, name, max_health, damage, armor, location_id " +
            "FROM creaturetemplate ORDER BY id";

        try (Connection connection = DriverManager.getConnection(DATABASE_URL);
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {

            while (results.next()) {
                String rarityValue = results.getString("rarity");
                // Boss encounters are intentionally excluded from regular random spawns for now.
                if ("BOSS".equalsIgnoreCase(rarityValue.trim())) {
                    continue;
                } // This exclusion should be removed when boss implementation is adjusted and finished.

                int locationId = results.getInt("location_id");
                Location location = locations.get(locationId);

                if (location == null) {
                    throw new SQLException(
                        "Creature template references unknown location ID: "
                            + locationId
                    );
                }

                Location.Rarity rarity;
                try {
                rarity = Location.Rarity.valueOf(rarityValue.trim());
                } catch (IllegalArgumentException e) {
                    throw new SQLException("Unknown creature rarity: " + rarityValue, e);
                }

                location.addSpawn(rarity, new Creature(
                    results.getString("name"),
                    results.getInt("max_health"),
                    results.getInt("damage"),
                    results.getInt("armor")
                ));
                }
            }
        }
    }
    }

    /** Reads and writes creatures instantiated for the current game. */
    public static final class CreatureRepository {
        private CreatureRepository() {
        }

        // TODO: Load, create, update, and remove current creature records.
    }

    /** Reads and writes player records. */
    public static final class PlayerRepository {
        private PlayerRepository() {
        }

        public static Object[] getPlayerById(int id) {
            String sql = "SELECT name, max_health, damage, armor FROM player WHERE id = ?";

            try (Connection connection = DriverManager.getConnection(DATABASE_URL);
                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setInt(1, id);

                try (ResultSet result = statement.executeQuery()) {
                    if (!result.next()) {
                        return null;
                    }

                    return new Object[] {
                        result.getInt("max_health"),
                        result.getInt("damage"),
                        5,
                        result.getInt("armor"),
                        result.getString("name")
                    };
                }
            } catch (SQLException e) {
                System.out.println("Could not fetch player: " + e.getMessage());
                return null;
            }
        }

        // TODO: Add player creation and save/update operations.
    }
}