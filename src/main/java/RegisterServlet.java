
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        String context = request.getContextPath();

        if (name == null || email == null ||
            password == null || confirmPassword == null ||
            name.isBlank() || email.isBlank() ||
            password.isBlank() || confirmPassword.isBlank()) {

            response.sendRedirect(context + "/register.html?error=empty");
            return;
        }

        name = name.trim();
        email = email.trim();

        if (!password.equals(confirmPassword)) {
            response.sendRedirect(context + "/register.html?error=password");
            return;
        }

        String checkSql = "SELECT user_id FROM users WHERE email = ?";
        String insertSql =
                "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            try (PreparedStatement check =
                    connection.prepareStatement(checkSql)) {

                check.setString(1, email);

                try (ResultSet result = check.executeQuery()) {
                    if (result.next()) {
                        response.sendRedirect(
                                context + "/register.html?error=exists");
                        return;
                    }
                }
            }

            String hashedPassword =
                    BCrypt.hashpw(password, BCrypt.gensalt(12));

            try (PreparedStatement insert =
                    connection.prepareStatement(insertSql)) {

                insert.setString(1, name);
                insert.setString(2, email);
                insert.setString(3, hashedPassword);
                insert.setString(4, "USER");

                insert.executeUpdate();
            }

            response.sendRedirect(context + "/login.html?registered=success");

        } catch (Exception e) {
            getServletContext().log("Registration failed", e);
            response.sendRedirect(context + "/register.html?error=server");
        }
    }
}
