package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.StaffModel;
import service.StaffService;


@WebServlet("/RegisterForm")
public class StaffRegisterController extends HttpServlet {
	StaffService server = new StaffService(); 
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
		String Id = request.getParameter("id");
		String Name = request.getParameter("name");
		String Role = request.getParameter("role");
		String Email= request.getParameter("email");
		String Password = request.getParameter("password");
		StaffModel set = new StaffModel(Id,Name,Role,Email,Password);
		String Result = server.StaffRegister(set);
		if(Result.equals("Staff registration is successful")) {
			response.sendRedirect("LoginForm.jsp");
		}else {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println("<h1 style='color:Blue'>"+Result+"</h1>");
		}
	}

}
