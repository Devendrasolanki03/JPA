package InfoBeans.JPADemo;

import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class App {

    public static void main(String[] args) {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("JPA");
        EntityManager em = factory.createEntityManager();
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n===== Employee Management Menu =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee by ID");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee by ID");
            System.out.println("5. View All Employees");
            System.out.println("6. Employees with Salary > X");
            System.out.println("7. Delete Employee by Name");
            System.out.println("8. Total Salary (SUM)");
            System.out.println("9. Average Salary (AVG)");
            System.out.println("10. Minimum Salary (MIN)");
            System.out.println("11. Maximum Salary (MAX)");
            System.out.println("12. Count Employees");
            System.out.println("13. Show Name & Salary");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            em.getTransaction().begin();
            String q;
            Query query;

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    Employee e = new Employee(id, name, salary);
                    em.persist(e);
                    System.out.println("✅ Employee Added");
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int id2 = sc.nextInt();
                    Employee emp = em.find(Employee.class, id2);
                    if (emp != null) {
                        System.out.println(emp);
                    } else {
                        System.out.println("⚠️ Employee Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID to Update: ");
                    int id3 = sc.nextInt();
                    Employee eu = em.find(Employee.class, id3);
                    if (eu != null) {
                        System.out.print("Enter New Name: ");
                        String newName = sc.next();
                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();
                        eu.setName(newName);
                        eu.setSalary(newSalary);
                        em.merge(eu);
                        System.out.println("✅ Employee Updated");
                    } else {
                        System.out.println("⚠️ Employee Not Found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID to Delete: ");
                    int id4 = sc.nextInt();
                    Employee ed = em.find(Employee.class, id4);
                    if (ed != null) {
                        em.remove(ed);
                        System.out.println("✅ Employee Deleted");
                    } else {
                        System.out.println("⚠️ Employee Not Found");
                    }
                    break;

                case 5:
                    q = "from Employee";
                    query = em.createQuery(q);
                    List<Employee> list = query.getResultList();
                    for (Employee emp5 : list) {
                        System.out.println(emp5);
                    }
                    break;

                case 6:
                    System.out.print("Enter Minimum Salary: ");
                    double minSal = sc.nextDouble();
                    q = "from Employee e where e.salary > :sl";
                    query = em.createQuery(q);
                    query.setParameter("sl", minSal);
                    List<Employee> list6 = query.getResultList();
                    for (Employee emp6 : list6) {
                        System.out.println(emp6);
                    }
                    break;

                case 7:
                    System.out.print("Enter Name to Delete: ");
                    String delName = sc.next();
                    q = "delete from Employee e where e.name = :n";
                    query = em.createQuery(q);
                    query.setParameter("n", delName);
                    int rows = query.executeUpdate();
                    System.out.println(rows > 0 ? "✅ Deleted" : "⚠️ Not Found");
                    break;

                case 8:
                    q = "select sum(e.salary) from Employee e";
                    query = em.createQuery(q);
                    Double sum = (Double) query.getSingleResult();
                    System.out.println("✅ Total Salary = " + sum);
                    break;

                case 9:
                    q = "select avg(e.salary) from Employee e";
                    query = em.createQuery(q);
                    Double avg = (Double) query.getSingleResult();
                    System.out.println("✅ Average Salary = " + avg);
                    break;

                case 10:
                    q = "select min(e.salary) from Employee e";
                    query = em.createQuery(q);
                    Double min = (Double) query.getSingleResult();
                    System.out.println("✅ Minimum Salary = " + min);
                    break;

                case 11:
                    q = "select max(e.salary) from Employee e";
                    query = em.createQuery(q);
                    Double max = (Double) query.getSingleResult();
                    System.out.println("✅ Maximum Salary = " + max);
                    break;

                case 12:
                    q = "select count(e) from Employee e";
                    query = em.createQuery(q);
                    Long count = (Long) query.getSingleResult();
                    System.out.println("✅ Total Employees = " + count);
                    break;

                case 13:
                    q = "select e.name, e.salary from Employee e";
                    query = em.createQuery(q);
                    List<Object[]> rows13 = query.getResultList();
                    for (Object[] row : rows13) {
                        System.out.println("Name: " + row[0] + ", Salary: " + row[1]);
                    }
                    break;

                case 0:
                    System.out.println("👋 Exiting...");
                    break;

                default:
                    System.out.println("⚠️ Invalid Choice");
            }
            em.getTransaction().commit();

        } while (choice != 0);

        em.close();
        factory.close();
        sc.close();
    }
}
