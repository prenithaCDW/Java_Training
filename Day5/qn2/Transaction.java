package qn2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

class Transaction{
    /** 
     *  Transaction between two bank accounts and user
     * @param args
     */
    // jdbc:postgresql://localhost:5432/java_training prenithasp Iamaboss$$12345
  public static void main(String[] args) {
    String URL = args[0];
    String USERNAME = args[1];
    String PASSWORD = args[2];

    Scanner sc = new Scanner(System.in);

    try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
      int ch = sc.nextInt();
      System.out.println("1. Create User\n2. Transact\n3. User detail\n4. Exit\n ch: ");
      while (ch != 4) {
        switch (ch) {
          case 1 -> createUser(conn, sc);
          case 2 -> transactionInfo(conn, sc);
          case 3 -> showUsers(conn, sc);
          case 4 -> System.out.println("GoodBye");
          default -> System.out.println("Invalid");
        }

        System.out.println("1. User Creation\n2. Transaction\n3. User detail\n4. Exit\n ch: ");
        ch = sc.nextInt();
      }
    } catch (SQLException e) {
      System.out.println("An error has occured: ");
      e.printStackTrace();
    }
    sc.close();
  }

  /** 
   * Creates user function
   * @param conn
   * @param sc
   */
  public static void createUser(Connection conn, Scanner sc) {
    System.out.print("Enter user name: ");
    String username = sc.next();

    System.out.print("Enter initial amount: ");
    int amount = sc.nextInt();

    if (amount < 0) {
      System.out.println("Invalid amount.");
      return;
    }

    String query = "insert into users (name, amount) values (?, ?)";
    try (PreparedStatement ps = conn.prepareStatement(query)) {
      ps.setString(1, username);
      ps.setInt(2, amount);
      ps.execute();
      System.out.println("User created successfully.");
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  /** 
   * Checks whether user exists
   * @param conn
   * @param userId
   * @return boolean
   */
  public static boolean userExists(Connection conn, int userId) {
    String query = "select 1 from users where id = ?";

    try (PreparedStatement ps = conn.prepareStatement(query)) {
      ps.setInt(1, userId);

      try (var rs = ps.executeQuery()) {
        if (!rs.next()) {
          return false;
        }
        return true;
      }
    } catch (SQLException e) {
      e.printStackTrace();
      return false;
    }
  }

  /** 
   * Contains transaction information
   * @param conn
   * @param sc
   */
  public static void transactionInfo(Connection conn, Scanner sc) {
    System.out.print("Enter source account no.: ");
    int src = sc.nextInt();

    System.out.print("Enter destination account no.: ");
    int dest = sc.nextInt();

    System.out.print("Enter amount to transer: ");
    int amount = sc.nextInt();

    if (amount <= 0) {
      System.out.println("Invalid amount.");
      return;
    }

    if (src == dest) {
      System.out.println("Cannot transfer to same account.");
      return;
    }

    if (!userExists(conn, src)) {
      System.out.println("Source user does not exist.");
      return;
    }

    if (!userExists(conn, dest)) {
      System.out.println("Destination user does not exist.");
      return;
    }

    String query = "select amount from users where id = ?";
    try (PreparedStatement ps = conn.prepareStatement(query)) {
      ps.setInt(1, src);

      try (var rs = ps.executeQuery()) {
        if (rs.next()) {
          int currentBalance = rs.getInt("amount");

          if (currentBalance >= amount) {
            System.out.println("Sufficient balance. Processing payments...");
            transferMoney(conn, src, dest, amount);
          } else {
            System.out.println("Insufficient balance");
            return;
          }
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  /** 
   * Transfers Money
   * @param conn
   * @param src
   * @param dest
   * @param amount
   */
  private static void transferMoney(Connection conn, int src, int dest, int amount) {
    try {
      conn.setAutoCommit(false);

      String query = "update users set amount = amount - ? where id = ?";
      try (PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, amount);
        ps.setInt(2, src);

        int rows = ps.executeUpdate();
        if (rows != 1) {
          throw new SQLException("Debit failed for source account.");
        }
      }

      query = "update users set amount = amount + ? where id = ?";
      try (PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, amount);
        ps.setInt(2, dest);

        int rows = ps.executeUpdate();
        if (rows != 1) {
          throw new SQLException("Debit failed for source account.");
        }
      }

      System.out.println("Transaction completed successfully.");
      conn.commit();
    } catch (SQLException e) {
      try {
        conn.rollback();
        System.out.println("Transaction failed. Rollback successful.");
      } catch (SQLException rollbackEx) {
        System.out.println("Rollback failed!");
        rollbackEx.printStackTrace();
      }
      e.printStackTrace();
    } finally {
      try {
        conn.setAutoCommit(true);
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }
  }

  /** 
   * Shows the users using id
   * @param conn
   * @param sc
   */
  public static void showUsers(Connection conn, Scanner sc) {
    try {
      System.out.print("Enter user account no.: ");
      int userId = sc.nextInt();

      String query = "select * from users where id = ?";
      try (PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, userId);

        try (var rs = ps.executeQuery()) {
          if (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int amount = rs.getInt("amount");

            System.out.println("--- User Found ---");
            System.out.println("ID     : " + id);
            System.out.println("Name   : " + name);
            System.out.println("Balance: " + amount);
          } else {
            System.out.println("No user found with ID: " + userId);
          }
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }
}