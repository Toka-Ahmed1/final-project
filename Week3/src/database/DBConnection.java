package sample.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.File;

public class DBConnection {

    public static Connection connect() {

        try {
            File file = new File("database/finalproject3.db");

            if (!file.exists()) {
                System.out.println("Database file not found!");
                return null;
            }

            String url = "jdbc:sqlite:" + file.getAbsolutePath();

            Connection con = DriverManager.getConnection(url);

            System.out.println("Database Connected Successfully!");

            return con;

        } catch (SQLException e) {

            System.out.println("Connection Failed!");
            e.printStackTrace();

            return null;
        }
    }

}
