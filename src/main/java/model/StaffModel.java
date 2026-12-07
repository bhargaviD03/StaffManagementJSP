package model;

public class StaffModel {
	private String staffid;
	private String staffname;
	private String staffrole;
	private String staffemail;
	private String staffpassword;
	
	public StaffModel(String staffid, String staffname, String staffrole, String staffemail, String staffpassword) {
		super();
		this.staffid = staffid;
		this.staffname = staffname;
		this.staffrole = staffrole;
		this.staffemail = staffemail;
		this.staffpassword = staffpassword;
	}
	
	public StaffModel() {
		
	}
	public String getStaffid() {
		return staffid;
	}
	public void setStaffid(String staffid) {
		this.staffid = staffid;
	}
	public String getStaffname() {
		return staffname;
	}
	public void setStaffname(String staffname) {
		this.staffname = staffname;
	}
	public String getStaffrole() {
		return staffrole;
	}
	public void setStaffrole(String staffrole) {
		this.staffrole = staffrole;
	}
	public String getStaffemail() {
		return staffemail;
	}
	public void setStaffemail(String staffemail) {
		this.staffemail = staffemail;
	}
	public String getStaffpassword() {
		return staffpassword;
	}
	public void setStaffpassword(String staffpassword) {
		this.staffpassword = staffpassword;
	}

}
