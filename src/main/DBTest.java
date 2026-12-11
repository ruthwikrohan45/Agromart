
package main;

import util.DBConnection;
import java.sql.Connection;

public class DBTest {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            if (con != null && !con.isClosed()) {
                System.out.println("Database Connected Successfully!");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
