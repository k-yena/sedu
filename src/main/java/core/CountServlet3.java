package core;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/count3")
public class CountServlet3 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html; charset=utf-8");
		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession();
		// 세션 객체는 각각의 클라이언트 별로 유지
		if(session.getAttribute("cnt") == null) {
			session.setAttribute("cnt", new int[1]); //최초 한번만 생성
		}
		int[] count = (int[])session.getAttribute("cnt");
		count[0]++;
		out.print("<h1>세션객체</h1><hr>");	
		out.print("<h3>당신은 "+ count[0] + "번째 방문입니다.</h3>");		
		out.close();
	}
}



