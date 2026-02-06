import dk.via.DataAccessObject;
import dk.via.Music;
import dk.via.Order;

import java.sql.SQLException;

void main() throws SQLException {
    Order order = DataAccessObject.loadFromDatabase();
    if (order == null) return;
    order.add(new Music(7, new BigDecimal("3.14"), Duration.of(194, ChronoUnit.SECONDS)));
    DataAccessObject.saveToDatabase(order);
}
