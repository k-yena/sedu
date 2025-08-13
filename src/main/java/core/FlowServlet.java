package core;

import java.io.IOException;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/FlowServlet")
public class FlowServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public void init(ServletConfig config) throws ServletException {
		System.out.println("init() 메서드 호출......"); // 최초 요청시에만, 매번 객체 생성하는 것이 아님
	}

	public void destroy() { // Servlet 객체가 사라질 때 호출(서버가 죽을 때)  
		System.out.println("destroy() 메서드 호출......");
	}

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("service() 메서드 호출......"); // 이미 객체 생성이 된 상태면 service() 계속 호출됨
	}

}
