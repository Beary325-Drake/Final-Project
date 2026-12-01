import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Central access point for loading and saving game data.
 * Each nested repository groups database operations for a related table or set
 * of tables. Implement the TODO repositories as those features are moved to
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

        // TODO: Load Location records from the location table.
        // TODO: Load directed links from locationconnection and connect the objects.
    }

    /** Reads skill definitions from the skill table. */
    public static final class SkillRepository {
        private SkillRepository() {
        }

        // TODO: Load skill definitions and map them to Skill objects.
    }

    /** Reads creature templates used to initialize encounters. */
    public static final class CreatureTemplateRepository {
        private CreatureTemplateRepository() {
        }

        // TODO: Load creature templates, filtered by location when needed.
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