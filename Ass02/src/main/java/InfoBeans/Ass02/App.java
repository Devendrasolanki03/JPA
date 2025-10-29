package InfoBeans.Ass02;

import jakarta.persistence.*;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("libraryPU");
		EntityManager em = emf.createEntityManager();
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("\n=== Library Management System ===");
			System.out.println("1. Add Book");
			System.out.println("2. View Book by ID");
			System.out.println("3. Update Book");
			System.out.println("4. Delete Book");
			System.out.println("5. Exit");
			System.out.print("Enter choice: ");
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				try {
					System.out.print("Enter Title: ");
					String title = sc.nextLine();
					System.out.print("Enter Author: ");
					String author = sc.nextLine();
					System.out.print("Enter Price: ");
					double price = sc.nextDouble();
					System.out.print("Enter Published Year: ");
					int year = sc.nextInt();

					Book book = new Book(title, author, price, year);

					em.getTransaction().begin();
					em.persist(book);
					em.getTransaction().commit();

					System.out.println(" Book added successfully with ID: " + book.getId());
				} catch (Exception e) {
					System.out.println(" Error: " + e.getMessage());
				}
				break;

			case 2:
				System.out.print("Enter Book ID: ");
				int idView = sc.nextInt();
				Book bookView = em.find(Book.class, idView);

				if (bookView != null) {
					System.out.println("📖 " + bookView);
				} else {
					System.out.println("⚠️ Book not found.");
				}
				break;

			case 3:
				System.out.print("Enter Book ID to update: ");
				int idUpdate = sc.nextInt();
				sc.nextLine();
				Book bookUpdate = em.find(Book.class, idUpdate);

				if (bookUpdate != null) {
					System.out.print("Enter New Title: ");
					bookUpdate.setTitle(sc.nextLine());
					System.out.print("Enter New Author: ");
					bookUpdate.setAuthor(sc.nextLine());
					System.out.print("Enter New Price: ");
					bookUpdate.setPrice(sc.nextDouble());
					System.out.print("Enter New Published Year: ");
					bookUpdate.setPublishedYear(sc.nextInt());

					em.getTransaction().begin();
					em.merge(bookUpdate);
					em.getTransaction().commit();

					System.out.println(" Book updated successfully.");
				} else {
					System.out.println(" Book not found.");
				}
				break;

			case 4:
				System.out.print("Enter Book ID to delete: ");
				int idDelete = sc.nextInt();
				Book bookDelete = em.find(Book.class, idDelete);

				if (bookDelete != null) {
					em.getTransaction().begin();
					em.remove(bookDelete);
					em.getTransaction().commit();
					System.out.println(" Book deleted successfully.");
				} else {
					System.out.println(" Book not found.");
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
				System.out.println("⚠️ Invalid choice. Try again.");
			}
		}
	}
}
