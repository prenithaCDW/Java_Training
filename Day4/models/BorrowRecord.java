package models;

import java.time.LocalDate;
/**
 * This class contains BorrowRecord structure and bookId,student,date,action
 **/
public class BorrowRecord {

  private int bookId;
  private String student;
  private LocalDate date;
  private String action;
  /**
   * BorrowRecord constructor
   **/
  public BorrowRecord(
    int bookId,
    String student,
    LocalDate date,
    String action
  ) {
    this.bookId = bookId;
    this.student = student;
    this.date = date;
    this.action = action;
  }

  /**
   * @return int
   */
  public int getBookId() {
    return bookId;
  }

  /**
   * @param bookId
   */
  public void setBookId(int bookId) {
    this.bookId = bookId;
  }

  /**
   * @return String
   */
  public String getStudent() {
    return student;
  }

  /**
   * @param student
   */
  public void setStudent(String student) {
    this.student = student;
  }

  /**
   * @return LocalDate
   */
  public LocalDate getDate() {
    return date;
  }

  /**
   * @param date
   */
  public void setDate(LocalDate date) {
    this.date = date;
  }

  /**
   * @return String
   */
  public String getAction() {
    return action;
  }

  /**
   * @param action
   */
  public void setAction(String action) {
    this.action = action;
  }

  /**
   * @return String
   */
  @Override
  public String toString() {
    return (
      "BorrowRecord [bookId=" +
      bookId +
      ", student=" +
      student +
      ", date=" +
      date +
      ", action=" +
      action +
      "]"
    );
  }
}
