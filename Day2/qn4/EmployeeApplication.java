// package qn4;

import java.util.HashMap;
import java.util.Scanner;

class Employee {

  static int id;
  private int empId;
  private String name;
  private double wage;
  private int service;
  static HashMap<Integer, Employee> employee = new HashMap<>();

  Employee() {
    this.empId = id++;
    employee.put(this.empId, this);
  }

  /**
   * Name should not be null
   * @param name
   */
  void setName(String name) {
    if (name.isEmpty()) throw new IllegalArgumentException("It has empty name");
    else this.name = name;
  }

  /**
   * @param wage
   * Minimum Wage should be above 5000
   */
  void setWage(double wage) {
    if (wage < 5000) 
        throw new IllegalArgumentException("It has less than minimum wage.Enyter again");
    
    else this.wage = wage;
  }

  /**
   * @param service
   * service year should not be nil
   */
  void setService(int service) {
    if (service <= 0)throw new IllegalArgumentException("It has negative service years");
    else this.service = service;
  }

  /** 
   * @return int
   */
  public int getEmpId() {
    return empId;
  }

  /**
   * @return int
   */
  int bonus() {
    if (service <5) return 0;
    else if (service < 10) return 2000;
    else if (service <20 ) return 10000;
    else if (service < 30) return 20000;
    else return 25000;
  }

  /**
   * @return double
   */
  double netsalary() {
    double bonus = bonus();
    double tax = wage * 0.3;
    return wage+bonus-tax;
    
  }

  void payslip() {
    System.out.println(
      "Employee Id: " +
        empId +
        "\nName of employee: " +
        name +
        "\nService of the employee: " +
        service +
        "\nWage of employee: " +
        netsalary() +
        "\nBonus: " +
        bonus()
    );
  }
}

class EmployeeApplication {

  public static void main(String[] args) {
    Employee employee2 = new Employee();
    employee2.setName("Preni");
    employee2.setWage(10000);
    employee2.setService(7);
    employee2.payslip();

    Scanner sc = new Scanner(System.in);
    while (true) {
      System.out.println("1. Create Employee 2. View Employee Details 3. Exit");
      int choice = sc.nextInt();
      sc.nextLine();
      switch (choice) {
        case 1: {
            Employee employee = new Employee();
            while (true) {
                System.out.print("Enter name: ");
                try {
                    String name=sc.nextLine();
                    employee.setName(name);
                    break;
                } catch (IllegalArgumentException e1) {
                    System.out.println(e1.getMessage());
                }
            }

            while (true) {
                System.out.println("Enter years of service: ");
                try {
                    int service = sc.nextInt();
                    employee.setService(service);
                    break;
                } catch (IllegalArgumentException e2) {
                    System.out.println(e2.getMessage());
                } finally {
                    sc.nextLine(); 
                }
            }
            while (true) {
                System.out.println("Enter wage: ");
                try {
                    double wage = sc.nextDouble();
                    employee.setWage(wage);
                    break;
                } catch (IllegalArgumentException e3) {
                    System.out.println(e3.getMessage());
                } finally {
                    sc.nextLine(); 
                }
            }
            System.out.println("\nEmployee created with ID: " + employee.getEmpId() + "\n");
        }
        break;
        case 2:
          System.out.println("Enter employee ID: ");
          int id = sc.nextInt();
          Employee emp = Employee.employee.get(id);
          emp.payslip();
          break;
        case 3:
          System.out.println("Exit");
          sc.close();
          return;
        default:
          System.out.println("Invalid choice");
          break;
      }
    }
  }
}
