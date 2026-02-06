package dk.via;

import java.sql.*;

public class DataAccessObject {
    public static void saveToDatabase(Order order) throws SQLException {
        // Untested. Doesn't work
        try (Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres");
             PreparedStatement statement = connection.prepareStatement("INSERT INTO orders VALUES (?, ?, ?)")) {
            statement.setBigDecimal(1, order.getPrice());
            // Do more
        }
    }

    public static Order loadFromDatabase() throws SQLException {
        // Untested. Doesn't work
        try (Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres");
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM orders")) {
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next())
                return new Order();
            else
                return null;
        }
    }
}
