package org.example;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import domains.common.LocalEnvDbConfig;
import domains.usecases.NormalUserUsecase;
import domains.usecases.NormalUserUsecaseJapaneseNotFoundException;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		var dbConfig = LocalEnvDbConfig.getInstance();
		var normalUserUsecase = NormalUserUsecase.getInstance(dbConfig);
		
		request.setCharacterEncoding("UTF-8");
		var en = request.getParameter("enText");
		var newJp = request.getParameter("jpText");
		var oldJp = ""; 
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			oldJp = normalUserUsecase.SearchByEnglish(en);
			normalUserUsecase.UpdateDictionary(en, newJp);
			
		}catch(NormalUserUsecaseJapaneseNotFoundException e) {
			var target_en = e.getEnglish();
			
			request.setAttribute("target_en", target_en);
			var nextPage = "/updateerror.jsp";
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
		
		request.setAttribute("en", en);
		request.setAttribute("newJp", newJp);
		request.setAttribute("oldJp", oldJp);
		var nextPage = "/resultupdate.jsp";
		var dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
	}
}
