package DatabaseDetails;

import java.sql.Connection;
import java.sql.DriverManager;

public class Createconnection {
   public static Connection con;
  static {
	 try {
		 Class.forName(Dbinfo.driver);
		 con = DriverManager.getConnection(Dbinfo.url, Dbinfo.username, Dbinfo.pass);
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
	
  }
  public static Connection getCon() {
	  return con;
  }
   
}
