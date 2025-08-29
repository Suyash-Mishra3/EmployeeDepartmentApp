//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        // PostgreSQL connection details
        String url = "jdbc:postgresql://localhost:5432/your_database";
        String user = "your_username";
        String password = "your_password";

        try {
            // Connect to PostgreSQL
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();

            // Drop tables if they already exist
            stmt.executeUpdate("DROP TABLE IF EXISTS employee");
            stmt.executeUpdate("DROP TABLE IF EXISTS department");

            // Create Department table
            stmt.executeUpdate("CREATE TABLE department (" +
                    "dept_id SERIAL PRIMARY KEY," +
                    "dept_name VARCHAR(50))");

            // Create Employee table
            stmt.executeUpdate("CREATE TABLE employee (" +
                    "emp_id SERIAL PRIMARY KEY," +
                    "emp_name VARCHAR(50)," +
                    "salary NUMERIC(10,2)," +
                    "dept_id INT REFERENCES department(dept_id))");

            // Insert into Department
            stmt.executeUpdate("INSERT INTO department (dept_name) VALUES " +
                    "('HR'), ('Finance'), ('IT'), ('Marketing')");

            // Insert into Employee
            stmt.executeUpdate("INSERT INTO employee (emp_name, salary, dept_id) VALUES " +
                    "('Alice', 50000, 1)," +
                    "('Bob', 60000, 2)," +
                    "('Charlie', 70000, 3)," +
                    "('David', 55000, 1)," +
                    "('Eve', 65000, 4)");

            // Query Employees with Departments
            ResultSet rs = stmt.executeQuery(
                    "SELECT e.emp_name, e.salary, d.dept_name " +
                            "FROM employee e JOIN department d ON e.dept_id = d.dept_id");

            System.out.println("Employee Details:");
            while (rs.next()) {
                System.out.println(rs.getString("emp_name") + " | " +
                        rs.getDouble("salary") + " | " +
                        rs.getString("dept_name"));
            }

            // Close connection
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
