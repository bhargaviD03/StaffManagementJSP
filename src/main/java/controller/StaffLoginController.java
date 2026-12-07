package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.StaffModel;
import service.StaffService;

@WebServlet("/LoginForm")
public class StaffLoginController extends HttpServlet {
	StaffService server = new StaffService(); 
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
		String Id = request.getParameter("id");
		String Password = request.getParameter("password");
		StaffModel get =new StaffModel();
		get.setStaffid(Id);
		get.setStaffpassword(Password);
		String result=server.StaffLogin(get);
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println("<h1 style='color:Green'>"+result+"</h1>");

}
}