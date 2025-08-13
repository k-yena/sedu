package lab;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/lotto1")
public class LottoServlet1 extends HttpServlet {
   private static final long serialVersionUID = 1L;

   protected void doGet(HttpServletRequest request, HttpServletResponse response)
         throws ServletException, IOException {

      response.setContentType("text/html;charset=utf-8");
      int lottoNum = (int) (Math.random() * 6) + 1;
      int selectNum = Integer.parseInt(request.getParameter("num"));
      System.out.printf("전달될 값 : %d, 추출된 값 : %d\n",selectNum, lottoNum);
      
      RequestDispatcher rd;
      if(lottoNum==selectNum) {
         rd = request.getRequestDispatcher("/clientexam/success.html"); 
         
      }else {
         rd = request.getRequestDispatcher("/clientexam/fail.html");
      }
      rd.forward(request,  response);

   }
}

