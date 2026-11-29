
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordMigration {

    public static void main(String[] args) {

        String selectSql =
                "SELECT user_id, password FROM users";

        String updateSql =
                "UPDATE users SET password = ? WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement select =
                     con.prepareStatement(selectSql);
             ResultSet rs = select.executeQuery();
             PreparedStatement update =
                     con.prepareStatement(updateSql)) {

            int count = 0;

            while (rs.next()) {
                int userId = rs.getInt("user_id");
                String password = rs.getString("password");

                if (password != null &&
                        !password.startsWith("$2")) {

                    String hashedPassword =
                            BCrypt.hashpw(password, BCrypt.gensalt(12));

                    update.setString(1, hashedPassword);
                    update.setInt(2, userId);
                    update.executeUpdate();

                    count++;
                }
            }

            System.out.println(
                    "Password migration completed successfully!");
            System.out.println("Passwords updated: " + count);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
