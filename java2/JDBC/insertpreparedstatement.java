/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jdbc1;
import java.sql.*;
/**
 *
 * @author Prarthana
 */
public class insertpreparedstatement {
    public static void main(String args[])
    {
        try{
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/emp";
            String unm = "root";
            String pass = "";
            Connection con = DriverManager.getConnection(url,unm,pass);
            
            Statement st = con.createStatement();
            String insertQry = "insert into emp values(?,?)";
            PreparedStatement pst = con.prepareStatement(insertQry);
            
            pst.setInt(1, 2);        
            pst.setString(2, "Krishna");
            
            pst.executeUpdate();
            System.out.println("Data is preparedinserted.");
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
