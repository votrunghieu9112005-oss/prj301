/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pe.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.model.registration.RegistrationDAO;

/**
 *
 * @author ADMIN
 */
public class LoginServlet extends HttpServlet {

    private final String SEARCH_PAGE = "search.html"; //gan url phai dung hang so, dat ten bien la chu IN HOA 
    private final String INVALID_PAGE = "invalid.html";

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
        PrintWriter out = response.getWriter();
        String url = INVALID_PAGE;
        //1.get toan bo thong tin cua nguoi dung
        String username = request.getParameter("txtUsername");
        String password = request.getParameter("txtPassword");
        
        try {
            //2.cotroller calls method of Model
            //2.1 controller se khoi tao DAO object(new operator)
            RegistrationDAO dao = new RegistrationDAO();
            //2.2 contrller se goi cac method cua DAO object
            boolean result = dao.checkLogin(username, password);
            //3. controller xu li ket qua
            if (result) {
                url = SEARCH_PAGE;
            }
            
        } catch (SQLException ex) { //dat o day vi la ham ao, ham processRequest la service(get,post) -> laf signature k them, xoa ,sua bat ki tham so nao
            log("LoginServlet _ SQL" + ex.getMessage());
        } catch (ClassNotFoundException ex) {
            log("LoginServlet _ Class Not Found" + ex.getMessage());
        } finally {
            //so 19.controller send dia chi DTO den View
            RequestDispatcher rd = request.getRequestDispatcher(url);
            rd.forward (request, response);
            //response.sendRedirect(url);  //sendRedirect di tu dau den cuoi, moi lan di bo tat ca cai j mang theo
                                        // giu tat ca moi thu la forward
            out.close();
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
