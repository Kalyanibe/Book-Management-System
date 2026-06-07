package implementation;

import java.io.IOException;
import java.io.PrintWriter;

import BookBean.BookBean;
import DAO.Bookdao;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/insert")
public class InsertImplementation extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter pw = resp.getWriter();
		resp.setContentType("text/html");
		Integer bid = Integer.parseInt(req.getParameter("bookId" ));
		String bname = req.getParameter("bookName");
		Integer bprice = Integer.parseInt(req.getParameter("bookPrice"));
		
		BookBean bb = new BookBean();
		bb.setBid(bid);
		bb.setBname(bname);
		bb.setBprice(bprice);
		
		Bookdao bd = new Bookdao();
		int k = bd.insertdata(bb);
		if(k >0) {
			pw.print("<script>");
			pw.print("alert('data inserted....')");
			pw.print("</script>");
		 req.getRequestDispatcher("home.html").include(req, resp);
		}
		else {
			pw.print("<script>");
			pw.print("alert('data can not inserted....')");
			pw.print("</script>");
		 req.getRequestDispatcher("home.html").include(req, resp);
		}
		
	}

}
