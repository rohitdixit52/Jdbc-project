import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

public class EmployeeDAO {

    // ADD EMPLOYEE
    public static void addEmployee(String name, String department, double salary){
        String query = "insert into employees(name, department, salary) Values (?, ?, ?)";
         try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setDouble(3, salary);

            ps.executeUpdate();
            System.out.println("✔ Employee added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW EMPLOYEE
        public static void viewEmployees() {
        String query = "SELECT * FROM employees";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\nID | Name | Department | Salary");
            System.out.println("--------------------------------");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("department") + " | "
                        + rs.getDouble("salary"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
     
      // UPDATE EMPLOYEE
     public static void updateEmployee(int id, String dept, double sal) {
        String query = "UPDATE employees SET department=?, salary=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, dept);
            ps.setDouble(2, sal);
            ps.setInt(3, id);

            ps.executeUpdate();
            System.out.println("✔ Employee updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  DELETE EMPLOYEE
      public static void deleteEmployee(int id) {
        String query = "DELETE FROM employees WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✔ Employee deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

     // 🔹 5. SEARCH EMPLOYEE
    public static void searchEmployee(int id) {
        String query = "SELECT * FROM employees WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nEmployee Found:");
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));
            } else {
                System.out.println("❌ No employee found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
