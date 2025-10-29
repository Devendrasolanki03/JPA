package InfoBeans.Ass03;

import jakarta.persistence.*;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("vehiclePU");
		EntityManager em = emf.createEntityManager();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("=== Vehicle Management System ===");
			System.out.println("1. Add Vehicle");
			System.out.println("2. View Vehicle by ID");
			System.out.println("3. Update Vehicle");
			System.out.println("4. Delete Vehicle");
			System.out.println("5. Exit");
			System.out.print("Enter choice: ");
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				try {
					System.out.print("Enter Brand: ");
					String brand = sc.nextLine();
					System.out.print("Enter Model: ");
					String model = sc.nextLine();
					System.out.print("Enter Type (Car/Bike/Truck): ");
					String type = sc.nextLine();
					System.out.print("Enter Price: ");
					double price = sc.nextDouble();

					Vehicle vehicle = new Vehicle(brand, model, type, price);

					em.getTransaction().begin();
					em.persist(vehicle);
					em.getTransaction().commit();

					System.out.println(" Vehicle added successfully with ID: " + vehicle.getId());
				} catch (Exception e) {
					System.out.println(" Error: " + e.getMessage());
				}
				break;

			case 2:
				System.out.print("Enter Vehicle ID: ");
				int idView = sc.nextInt();
				Vehicle vehicleView = em.find(Vehicle.class, idView);

				if (vehicleView != null) {
					System.out.println("🚘 " + vehicleView);
				} else {
					System.out.println(" Vehicle not found.");
				}
				break;

			case 3:
				System.out.print("Enter Vehicle ID to update: ");
				int idUpdate = sc.nextInt();
				sc.nextLine();
				Vehicle vehicleUpdate = em.find(Vehicle.class, idUpdate);

				if (vehicleUpdate != null) {
					System.out.print("Enter New Brand: ");
					vehicleUpdate.setBrand(sc.nextLine());
					System.out.print("Enter New Model: ");
					vehicleUpdate.setModel(sc.nextLine());
					System.out.print("Enter New Type: ");
					vehicleUpdate.setType(sc.nextLine());
					System.out.print("Enter New Price: ");
					vehicleUpdate.setPrice(sc.nextDouble());

					em.getTransaction().begin();
					em.merge(vehicleUpdate);
					em.getTransaction().commit();

					System.out.println(" Vehicle updated successfully.");
				} else {
					System.out.println(" Vehicle not found.");
				}
				break;

			case 4:
				System.out.print("Enter Vehicle ID to delete: ");
				int idDelete = sc.nextInt();
				Vehicle vehicleDelete = em.find(Vehicle.class, idDelete);

				if (vehicleDelete != null) {
					em.getTransaction().begin();
					em.remove(vehicleDelete);
					em.getTransaction().commit();
					System.out.println(" Vehicle deleted successfully.");
				} else {
					System.out.println(" Vehicle not found.");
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
