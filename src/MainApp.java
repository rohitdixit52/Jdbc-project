import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Dept: ");
                    String dept = sc.next();
                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();
                    EmployeeDAO.addEmployee(name, dept, sal);
                    break;

                case 2:
                    EmployeeDAO.viewEmployees();
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    System.out.print("New Department: ");
                    String ndept = sc.next();
                    System.out.print("New Salary: ");
                    double nsal = sc.nextDouble();
                    EmployeeDAO.updateEmployee(uid, ndept, nsal);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    EmployeeDAO.deleteEmployee(did);
                    break;

                case 5:
                    System.out.print("Enter ID to search: ");
                    int sid = sc.nextInt();
                    EmployeeDAO.searchEmployee(sid);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
                    sc.close();
            }
        }
    }
}
