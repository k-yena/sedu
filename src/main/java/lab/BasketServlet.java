package lab;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/basket")
public class BasketServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String pid = request.getParameter("pid");
		HttpSession session = request.getSession();

		if (session.getAttribute("basket") == null) {
			session.setAttribute("basket", new int[10]);
		}
		int[] basket = (int[]) session.getAttribute("basket");

		String msg;
		if (pid != null) {
			switch (pid) {
			case "p001":
				basket[0]++;
				break;
			case "p002":
				basket[1]++;
				break;
			case "p003":
				basket[2]++;
				break;
			case "p004":
				basket[3]++;
				break;
			case "p005":
				basket[4]++;
				break;
			case "p006":
				basket[5]++;
				break;
			case "p007":
				basket[6]++;
				break;
			case "p008":
				basket[7]++;
				break;
			case "p009":
				basket[8]++;
				break;
			case "p010":
				basket[9]++;
				break;
			}
		} else {
			// basket 리셋
			session.removeAttribute("basket");
			msg = "선택한 상품이 없어요";
			request.setAttribute("msg", msg);
		}

		request.setAttribute("pid", pid);
		request.getRequestDispatcher("/jspexam/basketResult.jsp").forward(request, response);
	}

}
