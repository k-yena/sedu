import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet({"/first","/first1","/first2"}) 
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// text/plain : 텍스트 컨텐트로 인식, html : html 컨텐트 파일로 지정 
		// test --> 이해할 수 없는 컨텐트가 왔으므로 응답된 내용을 저장  
		response.setContentType("text/html; charset=UTF8"); // 한글 깨짐 현상, ContentType을 객체 생성 전 먼저 설정해야함
		PrintWriter out = response.getWriter(); //요청을 보내온 클라이언트한테 내보내는(출력스트림객체 생성)
		// ?myname=또치 --> 값을 넣어서 리턴시킴, 넣지 않으면 null
		String name = request.getParameter("myname"); // 요청데이터 추출(쿼리문자열, 요청파라미터)
		out.println("<h1>현재 시간 : "+ new java.util.Date() +"</h1>");
		out.println("<h2>반가워요~~ : "+ name +"님!!</h2>");
		System.out.println("서블릿에서 표준출력해요~~~"); 
		out.close();  
	}
 
}
