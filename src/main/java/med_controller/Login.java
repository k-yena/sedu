package med_controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import med_model.LoginDTO;

@WebServlet("/auth/login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String userId = request.getParameter("email");
		String userPassword = request.getParameter("password");
		LoginDTO dto = new LoginDTO(); 
		if( userId != null && userId.length() != 0) {
			
		}
		
		dto.setEmail(userId);
		dto.setPassword(userPassword);
		request.setAttribute("dto", dto);
		
		request.getRequestDispatcher("/medgo/LoginView.jsp").forward(request, response);
	}

}
