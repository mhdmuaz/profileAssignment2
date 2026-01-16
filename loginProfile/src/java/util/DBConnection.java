/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

/**
 *
 * @author mhdmu
 */

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection createConnection() {

        Connection con = null;

        // 🔹 Assignment database
        String url = "jdbc:derby://localhost:1527/student_profiles";
        String username = "app";
        String password = "app";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully: " + con);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
