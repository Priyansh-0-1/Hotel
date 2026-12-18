package hotelmanagementsystem;

import java.sql.*;

public class conn {
    Connection c;
    Statement s;

    public conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Configure the database through environment variables so that
            // no credentials are stored in the source code, e.g.:
            //   DB_URL=jdbc:mysql://localhost:3306/hotelmanagementsystem
            //   DB_USER=your_mysql_user
            //   DB_PASSWORD=your_mysql_password
            String url = System.getenv().getOrDefault(
                    "DB_URL", "jdbc:mysql://localhost:3306/hotelmanagementsystem");
            String user = System.getenv().getOrDefault("DB_USER", "root");
            String password = System.getenv().getOrDefault("DB_PASSWORD", "");

            c = DriverManager.getConnection(url, user, password);
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
