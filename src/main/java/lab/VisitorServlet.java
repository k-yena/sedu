package lab;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/visitor")
public class VisitorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=utf-8");
		PrintWriter out = response.getWriter();
		LocalDateTime currentDateTime = LocalDateTime.now();    
		request.setCharacterEncoding("utf-8");
		String userName = request.getParameter("stname");
		String Memo = request.getParameter("memo");
		//getParameterValues를 써야하는 곳에 getParameter를 쓰면 처음값만 받음
		

		out.print("<h1>" + userName + "님이 "  +currentDateTime.getYear()+"년 "
				+currentDateTime.getMonthValue()+"월 "
				+currentDateTime.getDayOfMonth()+ "일에 남긴 글입니다.</h1>");
		out.print("<hr>");
		out.print("<h2>" + Memo + "</h2>");
 
		out.close();

	}

}
