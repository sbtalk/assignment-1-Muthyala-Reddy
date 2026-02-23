package com.first;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Third {
    static void main() {
        try (
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/training","root","root");

                PreparedStatement ps = con.prepareStatement("INSERT INTO Student VALUES (?,?,?)");
        ){
            ps.setInt(1,1);
            ps.setString(2,"Aisha");
            ps.setInt(3,34);
            ps.executeUpdate();

            ps.setInt(1,2);
            ps.setString(2,"harshitha");
            ps.setInt(3,67);
            ps.executeUpdate();

            ps.setInt(1,3);
            ps.setString(2,"Sonu");
            ps.setInt(3,78);
            ps.executeUpdate();

            ps.setInt(1,4);
            ps.setString(2,"Aditya");
            ps.setInt(3,12);
            ps.executeUpdate();

            ps.setInt(1,5);
            ps.setString(2,"chiku");
            ps.setInt(3,90);
            ps.executeUpdate();

            PreparedStatement pst2 = con.prepareStatement("select * from Student");
            ResultSet rs = pst2.executeQuery();

            System.out.println("Student Records:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("marks")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

