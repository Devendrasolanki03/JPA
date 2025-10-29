package InfoBeans.Ass02;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
    private Integer id;

    private String title;
    private String author;
    private Double price;
    private Integer publishedYear;

    // Constructors
    public Book() {}

    public Book(String title, String author, Double price, Integer publishedYear) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.publishedYear = publishedYear;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getPublishedYear() { return publishedYear; }
    public void setPublishedYear(Integer publishedYear) { this.publishedYear = publishedYear; }

    @Override
    public String toString() {
        return "Book [ID=" + id + ", Title=" + title + ", Author=" + author +
                ", Price=" + price + ", PublishedYear=" + publishedYear + "]";
    }
}