package com.practica.numerosOrdenados;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name="miServlet", urlPatterns ="/endpoint")
public class MiServlet extends HttpServlet {

	public MiServlet() {
		
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	throws ServletException, IOException{
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		String num1 = req.getParameter("numero1");
		String num2 = req.getParameter("numero2");
		String num3 = req.getParameter("numero3");
		String num4 = req.getParameter("numero4");
		String num5 = req.getParameter("numero5");
		
		Ordenar od = new Ordenar();
		String result = od.Ordenar(num1, num2, num3, num4, num5);
		
		out.println("<html><body>");
		out.println("<h1>Holaaaaa</h1>");
		out.println("<h3>"+result+"</h3>");
		out.println("</body></html>");
	}

}
