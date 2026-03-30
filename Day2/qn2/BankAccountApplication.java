package qn2;
import java.util.*;

/**
 * Create an abstract class of Bank Account
 */
abstract class BankAccount {

  private double balance;
  private int accountNumber;
  private String name;

  /**
   * Different Constructors of Bank Account for different sign ups
   */

  BankAccount() {
    this("Unknown", 0, 0);
  }

  BankAccount(String name, int accountNumber) {
    this(name, accountNumber, 0);
  }

  BankAccount(String name, int accountNumber, double balance) {
    this.name = name;
    this.accountNumber = accountNumber;
    if (balance >= 0) this.balance = balance;
    else {
      System.out.println("Invalid initial balance. Setting to 0.");
      this.balance = 0;
    }
  }

  /**
   * @return double
   */
  public double getBalance() {
    return balance;
  }

  /**
   * @return int
   */
  public int getAccountNumber() {
    return accountNumber;
  }

  /**
   * @return String
   */
  public String getName() {
    return name;
  }
  /**
   * @param name
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * @param balance
   */
  protected void setBalance(double balance) {
    this.balance = balance;
  }

  abstract void withdraw(double amount);
  /**
   * Bank Details displayed
   */
  public void display() {
    System.out.println(
      "Account Details\nName: " +
        getName() +
        "\nAccount Number:" +
        getAccountNumber() +
        "\nBalance: " +
        getBalance()
    );
  }
}

class KarurVysyaBank extends BankAccount {

  KarurVysyaBank() {
    // super();
  }

  KarurVysyaBank(String name, int accountNumber) {
    super(name, accountNumber);
  }

  KarurVysyaBank(String name, int accountNumber, double balance) {
    super(name, accountNumber, balance);
  }
  /**
   * Deposit amount
   */
  static void deposit(BankAccount account,double amount) {
    if (amount <= 0) {
      System.out.println("Deposit must be positive.\n");
      return;
    }
    account.setBalance(account.getBalance() + amount);
    System.out.println("Deposited: " + amount + "\n");
  }
  /**
   * Withdraw amount
   */
  void withdraw(double amount) {
    if (amount <= 0) {
      System.out.println("Withdrawal must be positive.");
      return;
    }
    if (amount > getBalance()) {
      System.out.println("Insufficient balance.\n");
      return;
    }
    setBalance(getBalance() - amount);
    System.out.println("Withdrawn: " + amount + "\n");
  }
}

class BankAccountApplication {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    KarurVysyaBank bank1 = new KarurVysyaBank();
    bank1.display();

    KarurVysyaBank bank2 = new KarurVysyaBank("Priya", 12654);
    bank2.display();
    KarurVysyaBank.deposit(bank2,1000);

    KarurVysyaBank bank3 = new KarurVysyaBank("Preni", 45672, 6000);
    bank3.display();
    bank3.withdraw(2000);

    HashMap<Integer, BankAccount> accounts = new HashMap<>();
    while (true) {
      System.out.println(
        ("1.Create Account 2.Deposit 3.Withdraw 4.Display 5.Exit")
      );
      int choice = sc.nextInt();
      switch (choice) {
        case 1:
          System.out.println("\nEnter name:");
          sc.nextLine();
          String name = sc.nextLine();
          System.out.println("Enter account number:");
          int accNo = sc.nextInt();
          if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists\n");
            break;
          }
          KarurVysyaBank user = new KarurVysyaBank(name, accNo);
          accounts.put(accNo, user);
          System.out.println("Account created\n");
          break;

        case 2:
          System.out.println("Enter account number:");
          accNo = sc.nextInt();
          if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found!");
            break;
          }
          System.out.println("Enter amount:");
          double deposit = sc.nextDouble();
          KarurVysyaBank.deposit(accounts.get(accNo), deposit);
          break;

        case 3:
          System.out.println("Enter account number:");
          accNo = sc.nextInt();
          if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found!");
            break;
          }
          System.out.println("Enter amount:");
          double withdraw = sc.nextDouble();
          accounts.get(accNo).withdraw(withdraw);
          break;

        case 4:
          System.out.println("Enter account number:");
          accNo = sc.nextInt();
          if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found!");
            break;
          }
          accounts.get(accNo).display();
          break;

        case 5:
          System.out.println("Exit");
          sc.close();
          return;

        default:
          System.out.println("Invalid choice");
      }
    }
  }
}