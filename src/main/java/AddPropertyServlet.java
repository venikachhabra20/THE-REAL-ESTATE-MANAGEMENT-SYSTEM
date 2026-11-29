
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addProperty")
public class AddPropertyServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String location = request.getParameter("location");
        String priceText = request.getParameter("price");
        String type = request.getParameter("propertyType");

        String bedroomsText = request.getParameter("bedrooms");
        String bathroomsText = request.getParameter("bathrooms");
        String areaText = request.getParameter("area_sqft");

        try {
            if (title == null || title.trim().isEmpty()
                    || location == null || location.trim().isEmpty()
                    || priceText == null || type == null) {
                response.sendRedirect("add-property.html?error=empty");
                return;
            }

            title = title.trim();
            location = location.trim();
            type = type.trim().toUpperCase();

            if (type.equals("LAND")) {
                type = "PLOT";
            }

            if (!type.matches("APARTMENT|HOUSE|VILLA|PLOT|COMMERCIAL")) {
                response.sendRedirect("add-property.html?error=type");
                return;
            }

            BigDecimal price = new BigDecimal(priceText);

            if (price.compareTo(BigDecimal.ZERO) <= 0) {
                response.sendRedirect("add-property.html?error=price");
                return;
            }

            int bedrooms = (bedroomsText == null || bedroomsText.isEmpty())
                    ? 0 : Integer.parseInt(bedroomsText);

            int bathrooms = (bathroomsText == null || bathroomsText.isEmpty())
                    ? 0 : Integer.parseInt(bathroomsText);

            Integer area = (areaText == null || areaText.isEmpty())
                    ? null : Integer.parseInt(areaText);

            String sql = "INSERT INTO properties "
                    + "(title, description, location, price, property_type, "
                    + "bedrooms, bathrooms, area_sqft) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, title);
                ps.setString(2, description);
                ps.setString(3, location);
                ps.setBigDecimal(4, price);
                ps.setString(5, type);
                ps.setInt(6, bedrooms);
                ps.setInt(7, bathrooms);

                if (area == null) {
                    ps.setNull(8, java.sql.Types.INTEGER);
                } else {
                    ps.setInt(8, area);
                }

                ps.executeUpdate();
            }

            response.sendRedirect("admin/dashboard.html?propertyAdded=success");

        } catch (NumberFormatException e) {
            response.sendRedirect("add-property.html?error=invalid");
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("add-property.html?error=db");
        }
    }
}
