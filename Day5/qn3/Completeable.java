// package qn3;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.concurrent.CompletableFuture;

class Completeable {

  /** 
   * @param args
   */
  // jdbc:postgresql://localhost:5432/student prenithasp Iamaboss$$12345

  public static void main(String[] args) {
    String URL = args[0];
    String USERNAME = args[1];
    String PASSWORD = args[2];

    Scanner sc = new Scanner(System.in);

    try (
      Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)
    ) {
      System.out.print("Enter student id to generate report: ");
      int id = sc.nextInt();

      String checkId="SELECT 1 FROM student WHERE student_id=?";
      try(PreparedStatement ps=conn.prepareStatement(checkId)){
        ps.setInt(1,id);
        try(var rs=ps.executeQuery()){
          if(!rs.next()){
            System.out.println("Student id doesnt exist");
            return;
          }
        }
      }

      /** 
       * Marks Details
       */
      CompletableFuture<String> marksFuture = CompletableFuture.supplyAsync(
        () -> {
          String query =
            "select max(marks) as high, avg(marks) as avg from marks where student_id = ?";
          try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
              if (rs.next()) {
                int maxMark = rs.getInt("high");
                double avgMark = rs.getDouble("avg");

                return (
                  "1.Maximum mark: " + maxMark + "\n" + "2.Average mark: " + avgMark
                );
              }
            }
          } catch (SQLException e) {
            return "Error fetching student marks.";
          }
          return "";
        }
      );
      /** 
       * Attendance Details
       */
      CompletableFuture<String> attendanceFuture =
        CompletableFuture.supplyAsync(() -> {
          String query =
            "select count(*) as total, " +
            "count(*) filter (where status = 'Present') as present " +
            "from attendance where student_id = ?";
          try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
              if (rs.next()) {
                int total = rs.getInt("total");
                int present = rs.getInt("present");
                double attendance=(present*100)/total;
                String status;
                if(attendance>70)
                    status="healthy";
                else
                    status="bad";

                return (
                  "3.Total: " +
                  total +
                  "\n" +
                  "4.Present days: " +
                  present +
                  "\n" +
                  "5.Attendance status: " +
                  status
                  
                );
              }
            }
          } catch (SQLException e) {
            return "Error fetching student attendance.";
          }
          return "";
        });

      CompletableFuture.allOf(marksFuture,attendanceFuture).join();
      System.out.println(marksFuture.join());
      System.out.print(attendanceFuture.join());
    } catch (SQLException e) {
      e.printStackTrace();
    }

    sc.close();
  }
}
