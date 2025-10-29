package InfoBeans.Ass01;

import jakarta.persistence.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("hospitalPU");
		EntityManager em = emf.createEntityManager();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n=== Hospital Management System ===");
			System.out.println("1. Add Patient");
			System.out.println("2. View Patient by ID");
			System.out.println("3. Update Patient");
			System.out.println("4. Delete Patient");
			System.out.println("5. Exit");
			System.out.print("Enter choice: ");
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				try {
					System.out.print("Enter Name: ");
					String name = sc.nextLine();
					System.out.print("Enter Age: ");
					int age = sc.nextInt();
					sc.nextLine();
					System.out.print("Enter Disease: ");
					String disease = sc.nextLine();
					System.out.print("Enter Admission Date (yyyy-MM-dd): ");
					String dateStr = sc.nextLine();

					Date admissionDate = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);

					Patient patient = new Patient(name, age, disease, admissionDate);

					em.getTransaction().begin();
					em.persist(patient);
					em.getTransaction().commit();

					System.out.println(" Patient added successfully with ID: " + patient.getId());
				} catch (Exception e) {
					System.out.println(" Error: " + e.getMessage());
				}
				break;

			case 2:
				System.out.print("Enter Patient ID: ");
				int idView = sc.nextInt();
				Patient patientView = em.find(Patient.class, idView);

				if (patientView != null) {
					System.out.println(" " + patientView);
				} else {
					System.out.println(" Patient not found.");
				}
				break;

			case 3:
				System.out.print("Enter Patient ID to update: ");
				int idUpdate = sc.nextInt();
				sc.nextLine();
				Patient patientUpdate = em.find(Patient.class, idUpdate);

				if (patientUpdate != null) {
					System.out.print("Enter New Name: ");
					patientUpdate.setName(sc.nextLine());
					System.out.print("Enter New Age: ");
					patientUpdate.setAge(sc.nextInt());
					sc.nextLine();
					System.out.print("Enter New Disease: ");
					patientUpdate.setDisease(sc.nextLine());
					System.out.print("Enter New Admission Date (yyyy-MM-dd): ");
					try {
						Date newDate = new SimpleDateFormat("yyyy-MM-dd").parse(sc.nextLine());
						patientUpdate.setAdmissionDate(newDate);
					} catch (Exception e) {
						System.out.println(" Invalid date. Keeping old date.");
					}

					em.getTransaction().begin();
					em.merge(patientUpdate);
					em.getTransaction().commit();

					System.out.println(" Patient updated successfully.");
				} else {
					System.out.println(" Patient not found.");
				}
				break;

			case 4:
				System.out.print("Enter Patient ID to delete: ");
				int idDelete = sc.nextInt();
				Patient patientDelete = em.find(Patient.class, idDelete);

				if (patientDelete != null) {
					em.getTransaction().begin();
					em.remove(patientDelete);
					em.getTransaction().commit();
					System.out.println(" Patient deleted successfully.");
				} else {
					System.out.println(" Patient not found.");
				}
				break;

			case 5:
				em.close();
				emf.close();
				sc.close();
				System.out.println("Exiting... Goodbye!");
				System.exit(0);
				break;

			default:
				System.out.println(" Invalid choice. Try again.");
			}
		}
	}
}
