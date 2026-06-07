package BookBean;

import java.io.Serializable;

public class BookBean implements Serializable{
	private Integer bid;
	private String bname;
	private Integer bprice;
	public BookBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getBid() {
		return bid;
	}
	public void setBid(Integer bid) {
		this.bid = bid;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public Integer getBprice() {
		return bprice;
	}
	public void setBprice(Integer bprice) {
		this.bprice = bprice;
	}
	
}
