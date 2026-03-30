package service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import models.Book;
import models.BorrowRecord;

public class Operation {

  Map<Integer, Book> booksById = new HashMap<>();
  Map<String, Set<Integer>> bookIdsByCategory = new HashMap<>();
  TreeSet<Integer> borrowedBook = new TreeSet<>();
  List<BorrowRecord> history = new ArrayList<>();
  Deque<Integer> recentlyViewed = new ArrayDeque<>();
  static int id = 0;

  //PART A
  /**
   * Create book
   * @param title
   * @param author
   * @param category
   * @return Book
   */
  public Book createBook(String title, String author, String category) {
    if (title == null || author == null || category == null) throw new RuntimeException(
      "Invalid values"
    );
    Book b = new Book(id, title, author, category);
    booksById.put(id, b);
    if (!bookIdsByCategory.containsKey(category)) {
      bookIdsByCategory.put(category, new TreeSet<>());
    }
    bookIdsByCategory.get(category).add(id);
    System.out.println("Book " + id + " was created successfully");
    id++;
    return b;
  }

  /**
   * Get book by id
   * Store book id in
   * @param id
   * @return Book
   */
  public Book getBookId(int id) {
    if (!booksById.containsKey(id)) throw new RuntimeException("Invalid id");
    if (recentlyViewed.contains(id)) {
      recentlyViewed.remove(id);
    }
    recentlyViewed.addFirst(id);

    if (recentlyViewed.size() > 5) {
      recentlyViewed.removeLast();
    }
    return booksById.get(id);
  }

  /**
   * Return all books
   * @return List<Book>
   */
  public List<Book> listAllBook() {
    return new ArrayList<>(booksById.values());
  }

  /**
   * List Book by category
   * @param category
   * @return
   */
  public List<Book> listAllBookCategory(String category) {
    if (!bookIdsByCategory.containsKey(category)) {
      throw new RuntimeException("Doesnt contain the category");
    }
    Set<Integer> listCategory = bookIdsByCategory.get(category);
    List<Book> listBookCategory = new ArrayList<>();
    for (int s : listCategory) {
      listBookCategory.add(booksById.get(s));
    }
    return listBookCategory;
  }

  /**
   * update title,author,category
   * @param id
   * @param title
   * @param author
   * @param category
   * @param choice
   * @return Book
   */
  public Book update(
    int id,
    String title,
    String author,
    String category,
    int choice
  ) {
    if (!booksById.containsKey(id)) throw new RuntimeException("Invalid id:");
    Book value = booksById.get(id);
    switch (choice) {
      case 1:
        if (!value.isBorrowed()) {
          value.setTitle(title);
        }
        return value;
      case 2:
        if (!value.isBorrowed()) {
          value.setAuthor(author);
        }
        return value;
      case 3:
        if (value.isBorrowed()) {
          throw new RuntimeException("Book is borrowed");
        }
        String oldCategory = value.getCategory();
        value.setCategory(category);
        Set<Integer> set = bookIdsByCategory.get(oldCategory);
        set.remove(id);
        if (!bookIdsByCategory.containsKey(category)) {
          bookIdsByCategory.put(category, new HashSet<>());
        }
        bookIdsByCategory.get(category).add(id);
        return value;
      default:
        System.out.println("Not possible as wrong choice");
        return value;
    }
  }

  /**
   * delete books by id
   * @param id
   * @return Book
   */
  public Book deleteBook(int id) {
    if (!booksById.containsKey(id)) throw new RuntimeException("Invalid id ");
    Book value = booksById.get(id);
    if (value.isBorrowed()) {
      throw new RuntimeException("The book is borrowed so cant be deleted ");
    }
    String category = value.getCategory();
    Set<Integer> set = bookIdsByCategory.get(category);
    set.remove(id);
    booksById.remove(id);
    return value;
  }

  /**
   * Borrowing book
   * @param bookId
   * @param studentName
   * @return BorrowRecord
   */
  //PART B
  public BorrowRecord borrowBook(int bookId, String studentName) {
    if (!booksById.containsKey(bookId)) throw new RuntimeException("Invalid id ");
    Book value = booksById.get(bookId);
    if (value.isBorrowed()) {
      throw new RuntimeException("The book is borrowed so cant be borrowed again");
    }
    LocalDate dateNow = LocalDate.now();
    value.setBorrowed(true);
    value.setBorrowedBy(studentName);
    value.setBorrowedOn(dateNow);
    BorrowRecord br = new BorrowRecord(bookId, studentName, dateNow, "BORROW");
    System.out.println("The borrowed book details are " + value);
    history.add(br);
    borrowedBook.add(bookId);
    return br;
  }

  /**
   * Returning book
   * @param bookId
   * @return BorrowRecord
   */
  public BorrowRecord returnBook(int bookId) {
    if (!booksById.containsKey(bookId)) throw new RuntimeException("Invalid id ");
    Book value = booksById.get(bookId);
    if (!value.isBorrowed()) {
      throw new RuntimeException("The book is not borrowed so cant return again ");
    }
    BorrowRecord br = new BorrowRecord(
      bookId,
      value.getBorrowedBy(),
      LocalDate.now(),
      "RETURN"
    );
    value.setBorrowed(false);
    value.setBorrowedBy(null);
    value.setBorrowedOn(null);
    System.out.println("The return book details are " + value);
    history.add(br);
    borrowedBook.remove(bookId);
    return br;
  }

  //PART C
  /**
   * Recently viewed 5 boooks
   */
  public void recentlyViewed() {
    System.out.println("The recently viewed 5 books are " + recentlyViewed);
  }

  /**
   * Shows all available books
   * @return List<Book>
   */
  //PART D
  public List<Book> allAvailableBook() {
    List<Book> book = booksById
      .values()
      .stream()
      .filter(b -> !b.isBorrowed())
      .sorted(Comparator.comparing(Book::getTitle))
      .toList();
    return book;
  }

  /**
   * Shows all borrowed books
   * @return List<Book>
   */
  public List<Book> allBorrowedBook() {
    List<Book> book = booksById
      .values()
      .stream()
      .filter(b -> b.isBorrowed())
      .sorted(Comparator.comparing(Book::getBorrowedOn).reversed())
      .toList();
    return book;
  }

  /**
   * Counts the book in a category
   * @return Map<String, Integer>
   */
  public Map<String, Integer> countBookCategory() {
    Map<String, Integer> map = bookIdsByCategory
      .entrySet()
      .stream()
      .collect(Collectors.toMap(s -> s.getKey(), s -> s.getValue().size()));
    return map;
  }

  /**
   * Displays top 3 borrowed books
   * @return List<Book>
   */
  public List<Book> threeBorrowedBooks() {
    List<Book> map = history
      .stream()
      .filter(b -> "BORROW".equals(b.getAction()))
      .collect(
        Collectors.groupingBy(BorrowRecord::getBookId, Collectors.counting())
      )
      .entrySet()
      .stream()
      .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
      .limit(3)
      .map(Map.Entry::getKey)
      .map(booksById::get)
      .toList();
    return map;
  }

  /**
   * Displays students who borrowed minimum of two books
   * @return List<String>
   */
  public List<String> studentBorrowMinTwo() {
    List<String> students = history
      .stream()
      .filter(b -> "BORROW".equals(b.getAction()))
      .collect(
        Collectors.groupingBy(BorrowRecord::getStudent, Collectors.counting())
      )
      .entrySet()
      .stream()
      .filter(e -> e.getValue() > 1)
      .map(Map.Entry::getKey)
      .toList();
    return students;
  }

  /**
   * Get books in a certain date range
   * @param after
   * @param before
   * @return List<Book>
   */
  public List<Book> getBooksInDateRange(LocalDate after, LocalDate before) {
    List<Book> book = history
      .stream()
      .filter(h -> "BORROW".equals(h.getAction()))
      .filter(h -> h.getDate().isBefore(before) && h.getDate().isAfter(after))
      .map(b -> getBookId(b.getBookId()))
      .toList();
    return book;
  }
}
