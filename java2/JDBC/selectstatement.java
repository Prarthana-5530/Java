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
public class selectstatement {
    public static void main(String args[]){
        try{
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/emp";
            String unm = "root";
            String pass = "";
            Connection con = DriverManager.getConnection(url,unm,pass);
            
            PreparedStatement pst = con.prepareStatement("Select * from eno = ?");
            pst.setInt(1, 5);
            pst.executeQuery();
            con.close();
            System.out.println("Recored retived.");
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
