import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OrderHandler extends Thread {
    private String customerName;
    private String menuItem;

    public OrderHandler(String customerName, String menuItem) {
        this.customerName = customerName;
        this.menuItem = menuItem;
    }

    @Override
    public void run() {
        System.out.println(customerName + " memesan " + menuItem);
        try {
            Thread.sleep(2000); 
            saveOrderToDatabase();
            System.out.println("Pesanan " + customerName + " selesai disajikan!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void saveOrderToDatabase() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "INSERT INTO orders (customer_name, menu_item, status) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, customerName);
            stmt.setString(2, menuItem);
            stmt.setString(3, "Selesai");
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
