package lab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/calc")
public class CalcServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=utf-8");
		PrintWriter out = response.getWriter();
		int firstNum = Integer.parseInt(request.getParameter("firstsum"));
		int lastNum = Integer.parseInt(request.getParameter("lastsum"));
		String operator = request.getParameter("operator");
		int sum;
		out.print("<h1>GET 방식으로 요청한 사칙 연산</h1>");
		out.print("<hr>");
		try {
			if (operator.equals("+")) { 
				sum = firstNum + lastNum;
			} else if (operator.equals("-")) {
				sum = firstNum - lastNum;
			} else if (operator.equals("*")) {
				sum = firstNum * lastNum;
			} else {
				sum = firstNum / lastNum;
			}
			out.print("<h2>결과 : " + sum + "</h2>");
		} catch (ArithmeticException e) {
			out.print("<h2>0으로 나눌수 없습니다.</h2>");
		}
		out.print("<a href='" + request.getHeader("referer") + "'>입력화면으로</a>"); // 서블릿을 요청한 URL을 추출하여 표현해라

		out.close();
	}

}
