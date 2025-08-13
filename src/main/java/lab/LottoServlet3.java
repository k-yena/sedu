package lab;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/lotto3")
public class LottoServlet3 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html; charset=utf-8");
		HttpSession session = request.getSession();
		String msg;
		boolean isFail = false;
		if (session.getAttribute("count") == null) {
			session.setAttribute("count", new int[1]);
			int[] count = (int[]) session.getAttribute("count");
			count[0]++;
		} else {
			int[] count = (int[]) session.getAttribute("count");
			if (count[0] < 3) {
				count[0]++;
			} else {
				//4번째
				msg ="더 이상 응모할 수 없어요... 브라우저를 재기동한 후에는 가능하답니다.";
				request.setAttribute("msg", msg);
				request.setAttribute("isFail", isFail);
				request.getRequestDispatcher("/jspexam/lottoResult.jsp").forward(request, response);
				return;
			}
		}

		int num = Integer.parseInt(request.getParameter("num"));
		int randnum = (int) (Math.random() * 6) + 1;
		System.out.println("전달된 값 : " + num + ",추출된 값 : " + randnum);
		
	
		
		String imginfo;
		if (num == randnum) {
			//성공
			//msg 이름으로 말을 보내야함
			msg = "당첨~~~ 추카추카";
			imginfo = "https://search.pstatic.net/sunny/?src=https%3A%2F%2Fpreview.gettyimagesbank.com%2F54%2F2015%2F04%2F89%2F889%2Fa9789889.jpg%3Fs%3D1024&type=a340";
		} else {
			//실패
			msg = "실패~~~ 아쉽아쉽";
			imginfo = "https://search.pstatic.net/common/?src=http%3A%2F%2Fblogfiles.naver.net%2FMjAyNTA0MjRfMTM4%2FMDAxNzQ1NDg0MDI2NzYz.SeZ6zOzvLffn1MKwkWN1KUBUvJbm0XqldLZz_NT224og.MTvEQH1r1Hu6FLfk_MWZHIZXFzZ5aJCM6uPCGzmCM30g.PNG%2Fimage.png&type=sc960_832";
			isFail = true;
		}
		request.setAttribute("msg", msg);
		request.setAttribute("imginfo", imginfo);
		request.setAttribute("isFail", isFail);		
		request.getRequestDispatcher("/jspexam/lottoResult.jsp").forward(request, response);
	}

}
