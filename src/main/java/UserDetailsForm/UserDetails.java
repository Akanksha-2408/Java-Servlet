package UserDetailsForm;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class UserDetails extends HttpServlet {
    public void init() throws ServletException {}
    //Get record by Email
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String email = req.getParameter("email");

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            conn = dbConnection.getConnection();
            String query = "select * from userdetails where email = ?";
            stmt = conn.prepareStatement(query);
            stmt.setString(1, email);

            rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                String password = rs.getString("password");
                out.println("User Data-<br/>");
                out.println("<br/>Name: " + name);
                out.println("<br/>Email: " + email);
                out.println("<br/>Password: " + password);
            } else {
                out.println("User not found");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    //Post-Add new user
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        String action = req.getPathInfo();

        if(action.equals("/insert")) {
            //Get request parameters
            String email = req.getParameter("email");
            String name = req.getParameter("name");
            String password = req.getParameter("password");

            res.setContentType("text/html");
            PrintWriter out = res.getWriter();

            Connection conn = null;
            PreparedStatement stmt = null;

            try {
                conn = dbConnection.getConnection();
                String query = "Insert into userdetails (email,name,password) values (?,?,?); ";
                stmt = conn.prepareStatement(query);
                stmt.setString(1, email);
                stmt.setString(2, name);
                stmt.setString(3, password);

                int result = stmt.executeUpdate();

                if (result > 0) {
                    out.print("<h1>New User added successfully !</h1>");
                } else {
                    out.print("<h1>Failed to add new user</h1>");
                }

            } catch (SQLException e) {
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } finally {
                try {
                    stmt.close();
                    conn.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }

            }
        } else if(action.equals("/delete")) {

            //Trying to implement config, context objects
            String email1 = getServletConfig().getInitParameter("Email");
            System.out.println("Config: " + email1);

            String email2 = getServletContext().getInitParameter("Email");
            System.out.println("Context: " + email2);

            String email = req.getParameter("email");

            Connection conn = null;
            Statement stmt = null;

            try {
                conn = dbConnection.getConnection();
                String query = ("delete from userdetails where email=" + "'" + email + "'");
                stmt = conn.createStatement();
                stmt.execute(query);

                int rs = stmt.executeUpdate(query) ;
                System.out.println(rs);

                PrintWriter out = res.getWriter();

                if(rs == 0) {
                    out.println("Deletion Successful !");
                } else {
                    out.println("Deletion Failed !");
                }

            } catch (SQLException e) {
                System.out.println("SQL Error: " + e.getMessage());
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch(NullPointerException e) {
                System.out.println("NullPointer Error");
            } finally {
                try {
                    if(stmt != null) {
                        stmt.close();
                    }
                    if(conn != null) {
                        conn.close();
                    }
                } catch (SQLException e) {
                    System.out.println("Cleanup Error: " + e.getMessage());
                }
            }
        }
    }

    public void destroy(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {}
}
