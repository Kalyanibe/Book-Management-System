package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import BookBean.BookBean;
import DatabaseDetails.Createconnection;
import jakarta.servlet.RequestDispatcher;

public class Bookdao {
	public int insertdata(BookBean bb) {
		int k = 0;
		try {
			Connection con  = Createconnection.getCon();
			PreparedStatement pst = con.prepareStatement("insert into book1 values(?,?,?)");
			pst.setInt(1,bb.getBid());
			pst.setString(2, bb.getBname());
			pst.setInt(3,bb.getBprice());
			k = pst.executeUpdate();
	
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return k;
	}
	
	 public int updatedata(BookBean bb) {
		 int k = 0;
		 try {
			 Connection con  = Createconnection.getCon();
			 PreparedStatement pst = con.prepareStatement("update book1 set bname=?,bprice=? where bid=?");
			 pst.setString(1, bb.getBname());
			 pst.setInt(2, bb.getBprice());
			 pst.setInt(3,bb.getBid());
			 k = pst.executeUpdate();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		 return k;
	 }
	 
	 public ArrayList<BookBean> retriveData(){
		 ArrayList<BookBean> a1 = new ArrayList<BookBean>();
		 try {
			Connection con = Createconnection.getCon();
			PreparedStatement pst = con.prepareStatement("select * from book1");
			ResultSet rs = pst.executeQuery();
			BookBean bb = null;
			while(rs.next()) {
				bb = new BookBean();
				bb.setBid(rs.getInt(1));
				bb.setBname(rs.getString(2));
				bb.setBprice(rs.getInt(3));
				a1.add(bb);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		 return a1;
	 }
	 
	 public BookBean retriveDatabyid(Integer bid) {
		 BookBean bb = null;
		 try {
			 Connection con = Createconnection.getCon();
				PreparedStatement pst = con.prepareStatement("select * from book1 where bid = ?");
				pst.setInt(1, bid);
				ResultSet rs = pst.executeQuery();
				
				while(rs.next()) {
					bb = new BookBean();
					bb.setBid(rs.getInt(1));
					bb.setBname(rs.getString(2));
					bb.setBprice(rs.getInt(3));
				}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		 return bb;
	 }
}
