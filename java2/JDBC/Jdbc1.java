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
public class Jdbc1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try{
        Class.forName("com.mysql.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306";
        String unm = "root";
        String pass = "";
        Connection con = DriverManager.getConnection(url,unm,pass);
        System.out.println("Connection successfull.");
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
