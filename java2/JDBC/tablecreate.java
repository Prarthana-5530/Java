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
public class tablecreate {
    public static void main(String[] args){
        try{
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/emp";
            String unm = "root";
            String pass = "";
            Connection con = DriverManager.getConnection(url,unm,pass);
            Statement st = con.createStatement();
            String qry = "create table emp(eno int, ename varchar(10))";
            st.executeUpdate(qry);
            System.out.println("Table created.");
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
