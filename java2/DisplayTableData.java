/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package unit3;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author bca
 */
@WebServlet(name = "DisplayTableData", urlPatterns = {"/DisplayData"})
public class DisplayTableData extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            try{
                //Load the Driver
                Class.forName("com.mysql.jdbc.Driver");

                //Create Connection
                String url = "jdbc:mysql://localhost:3306/servlet_db";
                String user = "root";
                String pass = "";
                Connection con = DriverManager.getConnection(url, user, pass);

                //Select Query with Statement
                String qry = "select * from  users";
                Statement st = con.createStatement();

                //Execute query
                ResultSet rs = st.executeQuery(qry);

                out.println("<table border=1>");
                //Table Headers
                out.println("<tr>");
                out.println("<td>Id</td>");
                out.println("<td>First Name</td>");
                out.println("<td>Last Name</td>");
                out.println("<td>City</td>");
                out.println("</tr>");
                //Print Data
                while(rs.next()){
                    out.println("<tr>");
                    out.println("<td>"+rs.getInt("id")+"</td>");
                    out.println("<td>"+rs.getString("first_name")+"</td>");
                    out.println("<td>"+rs.getString("last_name")+"</td>");
                    out.println("<td>"+rs.getString("city")+"</td>");
                    out.println("</tr>");
                }
                out.println("</table>");

            }catch(Exception e){
                System.out.println(e);
            }
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
