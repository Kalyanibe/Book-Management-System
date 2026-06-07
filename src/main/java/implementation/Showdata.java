package implementation;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import BookBean.BookBean;
import DAO.Bookdao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/show")
public class Showdata extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        ArrayList<BookBean> a1 = new Bookdao().retriveData();

        resp.setContentType("text/html");
        PrintWriter pw = resp.getWriter();

        pw.println("<html><body>");

        pw.println("<h2>Book Details</h2>");

        pw.println("<table border='1' cellpadding='10' cellspacing='0'>");

        pw.println("<tr>");
        pw.println("<th>Book ID</th>");
        pw.println("<th>Book Name</th>");
        pw.println("<th>Book Price</th>");
        pw.println("</tr>");

        for (BookBean bb : a1) {
            pw.println("<tr>");
            pw.println("<td>" + bb.getBid() + "</td>");
            pw.println("<td>" + bb.getBname() + "</td>");
            pw.println("<td>" + bb.getBprice() + "</td>");
            pw.println("</tr>");
        }

        pw.println("</table><br>");

        pw.println("<a href='home.html'><button>Back</button></a>");

        pw.println("</body></html>");
    }
}