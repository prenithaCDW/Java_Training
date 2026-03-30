import java.time.LocalDate;
import java.util.Scanner;
import models.Book;
import service.Operation;

public class Main {

  /**
   * @param args
   */
  public static void main(String[] args) {
    Operation op = new Operation();
    op.createBook("Harry Potter", "JK Rowling", "Fantasy");
    op.createBook("Throne of Glass", "Sarah J Mass", "Fantasy");
    op.createBook("Cruel Prince", "Holly Black", "Fantasy");
    op.createBook("Secret of Life", "Rosalind Franklin", "Self Help");
    op.createBook("The Shadow Gate", "Lena Morris", "Fantasy");
    op.createBook("Whispers in the Dark", "Evan Carter", "Mystery");
    op.createBook("A Love Worth Keeping", "Mia Thompson", "Romance");
    op.createBook("The Last Witness", "Daniel Cross", "Thriller");
    op.createBook("Winds of Heritage", "Arthur Bennett", "Classic");
    op.createBook("Rise and Reset", "Clara Jennings", "Self Help");
    op.createBook("Dragons of Evermore", "Talia Greenwood", "Fantasy");
    op.createBook("The Forgotten Key", "Robert Hale", "Mystery");
    op.createBook("Hearts in Spring", "Ava Williams", "Romance");
    op.createBook("Chasing Shadows", "Mark Ellis", "Thriller");
    op.createBook("Tales of Old Rivers", "Henry Whitman", "Classic");
    op.createBook("Mind Over Noise", "Sophie Lane", "Self Help");
    Scanner sc = new Scanner(System.in);
    int choice;

    do {
      System.out.println(
        """
        Library Menu:
        1. Create Book
        2. Get Book by ID
        3. List All Books
        4. List Books by Category
        5. Update
        6. Delete Book
        7. Borrow Book
        8. Return Book
        9. Recently Viewed Books
        10. All Available Books
        11. All Borrowed Books
        12. Count Books by Category
        13. Top 3 Borrowed Books
        14. Students Who Borrowed Min 2 Books
        15. Books Borrowed in Date Range
        0. Exit
        Enter your choice:"""
      );

      choice = sc.nextInt();
      sc.nextLine();

      switch (choice) {
        case 1:
          System.out.print("Enter Title: ");
          String title = sc.nextLine();
          System.out.print("Enter Author: ");
          String author = sc.nextLine();
          System.out.print("Enter Category: ");
          String category = sc.nextLine();
          try {
            op.createBook(title, author, category);
            System.out.println("Book Created Successfully!");
          } catch (Exception e) {
            System.out.println(e.getMessage());
          }
          break;
        case 2:
          System.out.print("Enter Book ID: ");
          int id2 = sc.nextInt();
          try {
            System.out.println("The book id we got is\n" + op.getBookId(id2));
          } catch (Exception e) {
            System.out.println(e.getMessage());
          }
          break;
        case 3:
          System.out.println("The List of all Books is\n" + op.listAllBook());
          break;
        case 4:
          System.out.print("Enter Category: ");
          String cat4 = sc.nextLine();
          try {
            System.out.println(
              "All books displayed by category is\n" +
                op.listAllBookCategory(cat4)
            );
          } catch (Exception e) {
            System.out.println(e.getMessage());
          }
          break;
        case 5:
          System.out.print("Enter Book ID: ");
          int id = sc.nextInt();
          sc.nextLine();
          System.out.println(
            "What do you want to update? 1.Title 2.Author 3.Category.\n Enter choice"
          );
          int updateChoice=sc.nextInt();
          sc.nextLine();
          String e_title = "";
          String e_author = "";
          String e_category = "";

          switch (updateChoice) {
            case 1:
              System.out.print("Enter New Title: ");
              e_title = sc.nextLine();
              break;
            case 2:
              System.out.print("Enter New Author: ");
              e_author = sc.nextLine();
              break;
            case 3:
              System.out.print("Enter New Category: ");
              e_category = sc.nextLine();
              break;
            default:
              System.out.println("Invalid update choice!");
              break;
          }

          try {
            Book updated = op.update(id, e_title, e_author, e_category, updateChoice);

            System.out.println("Book Updated: " + updated);
          } catch (Exception e) {
            System.out.println(e.getMessage());
          }

          break;
        case 6:
          System.out.print("Enter Book ID: ");
          int id8 = sc.nextInt();
          try {
            System.out.println("The deleted book id is " + op.deleteBook(id8));
          } catch (Exception e) {
            System.out.println(e.getMessage());
          }
          break;
        case 7:
          System.out.print("Enter Book ID: ");
          int id9 = sc.nextInt();
          sc.nextLine();
          System.out.print("Enter Student Name: ");
          String student = sc.nextLine();
          try {
            System.out.println("Borrow book " + op.borrowBook(id9, student));
          } catch (Exception e) {
            System.out.println(e.getMessage());
          }
          break;
        case 8:
          System.out.print("Enter Book ID: ");
          int id10 = sc.nextInt();
          try {
            System.out.println("Return booke is " + op.returnBook(id10));
          } catch (Exception e) {
            System.out.println(e.getMessage());
          }
          break;
        case 9:
          op.recentlyViewed();
          break;
        case 10:
          System.out.println("All available books " + op.allAvailableBook());
          break;
        case 11:
          System.out.println("All borrowed Books " + op.allBorrowedBook());
          break;
        case 12:
          System.out.println("Count Book by Category " + op.countBookCategory());
          break;
        case 13:
          System.out.println(
            "All three borrowed books " + op.threeBorrowedBooks()
          );
          break;
        case 14:
          System.out.println(
            "Students who borrowed minimum two books " + op.studentBorrowMinTwo()
          );
          break;
        case 15:
          System.out.print("Enter Start Date (YYYY-MM-DD): ");
          LocalDate d1 = LocalDate.parse(sc.nextLine());
          System.out.print("Enter End Date (YYYY-MM-DD): ");
          LocalDate d2 = LocalDate.parse(sc.nextLine());
          System.out.println(op.getBooksInDateRange(d1, d2));
          break;
        case 0:
          System.out.println("Exiting program...");
          break;
        default:
          System.out.println("Invalid choice. Try again.");
      }
    } while (choice != 0);

    sc.close();
  }
}
