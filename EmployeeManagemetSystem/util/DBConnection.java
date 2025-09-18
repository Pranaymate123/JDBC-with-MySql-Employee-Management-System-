package EmployeeManagemetSystem.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String username="root";
    private  static final String password ="123";
    private  static final String driver="com.mysql.cj.jdbc.Driver";
    private static final  String url="jdbc:mysql://localhost:3306/empdb";

    static {
        try {
            //load the driver
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public static Connection  getConnection()
    {
        Connection con=null;
        try{
             con= DriverManager.getConnection(url,username,password);
        }
        catch (SQLException ex)
        {
            System.out.println(ex.getMessage());
            ex.printStackTrace();
        }
        return con;
    }
}
