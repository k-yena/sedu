package lab;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/lotto2")
public class LottoServlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html; charset=utf-8");
		HttpSession session = request.getSession();

		if (session.getAttribute("count") == null) {
			session.setAttribute("count", new int[1]);
			int[] count = (int[]) session.getAttribute("count");
			count[0]++;
		} else {
			int[] count = (int[]) session.getAttribute("count");
			if (count[0] < 3) {
				count[0]++;
			} else {
				RequestDispatcher countover = request.getRequestDispatcher("/clientexam/impossible.html");
				countover.forward(request, response);
				return; // 이미 forward 했는데 아래에 또 forward 하면 예외 발생하므로 아래로 내려가지 않도록 수행종료 시켜줌
			}
		}

		int num = Integer.parseInt(request.getParameter("num"));
		int randnum = (int) (Math.random() * 6) + 1;
		System.out.println("전달된 값 : " + num + ",추출된 값 : " + randnum);
		RequestDispatcher successrd = request.getRequestDispatcher("/clientexam/success.html");
		RequestDispatcher failrd = request.getRequestDispatcher("/clientexam/fail.html");

		if (num == randnum) {
			successrd.forward(request, response);
		} else {
			failrd.forward(request, response);
		}
	}

}
