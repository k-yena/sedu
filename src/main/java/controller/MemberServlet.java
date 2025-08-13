package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.MemberDTO;

@WebServlet("/member")
public class MemberServlet extends HttpServlet { 
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		String userName = request.getParameter("name");
		String userNumber = request.getParameter("phone");
		String userId = request.getParameter("id");
		String userPassword = request.getParameter("pw");
		MemberDTO dto = new MemberDTO();
		if(userName==null||userName.length()==0) {
			userName="없음";
		}
		if(userNumber==null || userNumber.length()==0) {
			userNumber="없음";
		}
		if(userId==null || userId.length()==0) {
			userId="없음";
		}
		if(userPassword==null || userPassword.length()==0) {
			userPassword="없음";
		}
		dto.setName(userName);
		dto.setNumber(userNumber);
		dto.setId(userId);
		dto.setPassword(userPassword);
		request.setAttribute("dto", dto);

		request.getRequestDispatcher("/jspexam/memberView.jsp").forward(request, response);

	}

}
