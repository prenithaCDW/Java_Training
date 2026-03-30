package models;

import java.time.LocalDate;
/**
 * This class contains Book structure and id,title,auhtor,category,isBorrowed,borrowedBy,borrowedOn
 */
public class Book {

  private int id;
  private String title;
  private String author;
  private String category;
  private boolean isBorrowed;
  private String borrowedBy;
  private LocalDate borrowedOn;

  /**
   *Book constructor
   */
  public Book(int id, String title, String author, String category) {
    this.id = id;
    this.title = title;
    this.author = author;
    this.category = category;
  }

  /**
   * @return int
   */
  public int getId() {
    return id;
  }

  /**
   * @param id
   */
  public void setId(int id) {
    this.id = id;
  }

  /**
   * @return String
   */
  public String getTitle() {
    return title;
  }

  /**
   * @param title
   */
  public void setTitle(String title) {
    this.title = title;
  }

  /**
   * @return String
   */
  public String getAuthor() {
    return author;
  }

  /**
   * @param author
   */
  public void setAuthor(String author) {
    this.author = author;
  }

  /**
   * @return String
   */
  public String getCategory() {
    return category;
  }

  /**
   * @param category
   */
  public void setCategory(String category) {
    this.category = category;
  }

  /**
   * @return boolean
   */
  public boolean isBorrowed() {
    return isBorrowed;
  }

  /**
   * @param isBorrowed
   */
  public void setBorrowed(boolean isBorrowed) {
    this.isBorrowed = isBorrowed;
  }

  /**
   * @return String
   */
  public String getBorrowedBy() {
    return borrowedBy;
  }

  /**
   * @param borrowedBy
   */
  public void setBorrowedBy(String borrowedBy) {
    this.borrowedBy = borrowedBy;
  }

  /**
   * @return LocalDate
   */
  public LocalDate getBorrowedOn() {
    return borrowedOn;
  }

  /**
   * @param borrowedOn
   */
  public void setBorrowedOn(LocalDate borrowedOn) {
    this.borrowedOn = borrowedOn;
  }

  /**
   * @return String
   */
  @Override
  public String toString() {
    return (
      "Book [id=" +
      id +
      ", title=" +
      title +
      ", author=" +
      author +
      ", category=" +
      category +
      ", isBorrowed=" +
      isBorrowed +
      ", borrowedBy=" +
      borrowedBy +
      ", borrowedOn=" +
      borrowedOn +
      "]"
    );
  }
}
