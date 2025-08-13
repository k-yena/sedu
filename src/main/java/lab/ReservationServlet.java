package lab;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/reservation")
public class ReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=utf-8");
		PrintWriter out = response.getWriter();
		request.setCharacterEncoding("utf-8");
		String userName = request.getParameter("stname");
		String room = request.getParameter("room");
		String addRequest[] = request.getParameterValues("add");
		String Date = request.getParameter("day");
		LocalDate date = LocalDate.parse(Date); // String 을 LocalDate 형식으로 

		out.print("<h1 style=\"color:blue\">" + userName + "님의 예약 내용</h1>");
		out.print("<hr>");
		out.print("<ul>");
		out.print("<li>선택한 룸 : " + room + "</li>");
		out.print("<li>추가 요청 사항 : ");
		if (addRequest != null && addRequest.length != 0) {
			for (int i = 0; i < addRequest.length; i++) {
				out.print(addRequest[i]);
				if (i != addRequest.length - 1) {
					out.print(", ");
				}
			}
		}
		out.print("</li>");
		out.print("<li>예약날짜 : " + date.getYear() + "년 " + date.getMonthValue() + "월 " + date.getDayOfMonth() + "일"
				+ "</li>");
		out.print("</ul>");
		out.close();

	}

}
