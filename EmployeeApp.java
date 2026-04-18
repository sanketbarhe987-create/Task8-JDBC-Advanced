import java.sql.*;
import java.util.ArrayList;

public class EmployeeApp {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/companydb";
        String user = "root";
        String password = "";

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);

            // Disable auto commit
            con.setAutoCommit(false);

            // PreparedStatement for insert
            String sql = "INSERT INTO employee(name, department, salary) VALUES (?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Sanket");
            ps.setString(2, "IT");
            ps.setDouble(3, 45000);
            ps.executeUpdate();

            ps.setString(1, "Amit");
            ps.setString(2, "HR");
            ps.setDouble(3, 35000);
            ps.executeUpdate();

            // Commit transaction
            con.commit();
            System.out.println("Transaction Committed");

            // Retrieve data
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM employee");

            ArrayList<Employee> list = new ArrayList<>();

            while (rs.next()) {
                Employee e = new Employee(
                        rs.getInt("emp_id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                );
                list.add(e);
            }

            System.out.println("\nEmployee Records");
            for (Employee emp : list) {
                emp.display();
            }

        } catch (Exception e) {
            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("Transaction Rolled Back");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
    }
}