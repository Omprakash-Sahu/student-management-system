package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Student;
import util.DBConnection;

public class Main {
    public static void main(String[] args) {
        
        try {

            Connection connection = DBConnection.getConnection();
            System.out.println("Connection established!");

            // INSERT operation using PreparedStatement

            // String query = "INSERT INTO students(roll_no, name, email, age) VALUES(?, ?, ?, ?)";
            // PreparedStatement ps = connection.prepareStatement(query);

            // ps.setString(1, "24CSE241");
            // ps.setString(2, "Omprakash Sahu");
            // ps.setString(3, "24cse241.omprakashsahu@giet.edu");
            // ps.setInt(4, 21);

            // int result = ps.executeUpdate();
            // if (result > 0) {
            //     System.out.println("Data inserted successfully!");
            // } else {
            //     System.out.println("Data insertion failed!");
            // }

            // ps.close();

            // SELECT operation using PreparedStatement

            String selectQuery = "SELECT * FROM students";
            PreparedStatement psSelect = connection.prepareStatement(selectQuery);
            ResultSet rs = psSelect.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String rollNo = rs.getString("roll_no");
                String name = rs.getString("name");
                String email = rs.getString("email");
                int age = rs.getInt("age");
                Student student = new Student(id, rollNo, name, email, age);
                System.out.println(student);
            }

            rs.close();
            psSelect.close();

            connection.close();

        } catch (SQLException e) {

            System.out.println(e.getMessage());
            e.printStackTrace();

        }

    }
}
