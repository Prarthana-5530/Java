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
public class updatestatement {
    public static void main(String args[]){
        try{
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/emp";
            String unm = "root";
            String pass = "";
            Connection con = DriverManager.getConnection(url,unm,pass);
            String qry = "update emp set ename = 'shyam' where eno = 2";
            Statement  st = con.createStatement();
            st.executeUpdate(qry);
            con.close();
        }catch(Exception e){
        System.out.println(e);
        }
    }
}
