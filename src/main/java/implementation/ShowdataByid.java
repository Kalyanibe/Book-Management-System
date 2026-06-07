package implementation;

import java.io.IOException;
import java.io.PrintWriter;

import BookBean.BookBean;
import DAO.Bookdao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/searchBook")
public class ShowdataByid extends HttpServlet{
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    resp.setContentType("text/html");
	    PrintWriter pw = resp.getWriter();

	    int bid = Integer.parseInt(req.getParameter("bookId"));

	    BookBean bb = new Bookdao().retriveDatabyid(bid);

	    if (bb != null) {
	        pw.println("<h2>Book Details</h2>");
	        pw.println("Book ID : " + bb.getBid() + "<br>");
	        pw.println("Book Name : " + bb.getBname() + "<br>");
	        pw.println("Book Price : " + bb.getBprice() + "<br><br>");
	    } else {
	        pw.println("<h2>Book Not Found</h2>");
	    }

	    pw.println("<a href='home.html'><button>Back</button></a>");
	}
}
