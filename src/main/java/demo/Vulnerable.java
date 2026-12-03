package demo;

import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;

/** Test class with deliberate security issues. Do not use this code. */
public class Vulnerable {

  public Connection connect() throws SQLException {
    String user = "admin";
    String password = "Xk9mP2vL8qR4";
    return DriverManager.getConnection("jdbc:mysql://localhost/test?user=" + user + "&password=" + password);
  }

  public byte[] hash(String value) throws Exception {
    return MessageDigest.getInstance("MD5").digest(value.getBytes());
  }

  public int token() {
    return new Random().nextInt();
  }

  public void find(Connection connection, String name) throws SQLException {
    Statement statement = connection.createStatement();
    statement.executeQuery("SELECT * FROM users WHERE name = '" + name + "'");
  }
}
