package org.example;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import domains.common.LocalEnvDbConfig;
import domains.usecases.NormalUserUsecase;
import domains.usecases.NormalUserUsecaseCantCreateException;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		var dbConfig = LocalEnvDbConfig.getInstance();
		var normalUserUsecase = NormalUserUsecase.getInstance(dbConfig);
		
		request.setCharacterEncoding("UTF-8");
		var en = request.getParameter("enText");
		var jp = request.getParameter("jpText");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			normalUserUsecase.RegisterDictionary(en, jp);
		}catch(NormalUserUsecaseCantCreateException e) {
			var target_en = e.getEn();
			
			request.setAttribute("registerEn", target_en);
			var nextPage = "/registererror.jsp";
			var dispatcher = request.getRequestDispatcher(nextPage);
			dispatcher.forward(request, response);
			return;
		}catch (Exception e) {
			request.setAttribute("message", e.toString());
			var nextPage = "/unknownerror.jsp";
			var dispatcher = request.getRequestDispatcher(nextPage);
			dispatcher.forward(request, response);
			return;
		}
		
		request.setAttribute("registerEn", en);
		request.setAttribute("registerJp", jp);
		var nextPage = "/resultresister.jsp";
		var dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		return;
	}
}