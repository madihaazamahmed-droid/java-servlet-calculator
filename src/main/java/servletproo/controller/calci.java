package servletproo.controller;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/z")
public class calci extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
	    String a = req.getParameter("v1");
	    String b = req.getParameter("v2");
	    char ch = req.getParameter("v3").charAt(0);
	    int ca = Integer.parseInt(a);
	    int cb = Integer.parseInt(b);
	    int result = 0;
	    switch (ch) {
	        case '+':

	            result = ca + cb;

	            break;



	        case '-':

	            result = ca - cb;

	            break;



	        case '*':

	            result = ca * cb;

	            break;



	        case '/':

	            result = ca / cb;

	            break;



	        default:

	            resp.getWriter().print("Invalid operator");

	            return;

	    }



	    resp.getWriter().print("Result: " + result);

	}

}



