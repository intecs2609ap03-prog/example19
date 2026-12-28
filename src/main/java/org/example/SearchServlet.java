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

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		var dbConfig = LocalEnvDbConfig.getInstance();
		var normalUserUsecase = NormalUserUsecase.getInstance(dbConfig);
		
		request.setCharacterEncoding("UTF-8");
		var searchText = request.getParameter("searchText");

		var searchResult = "";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			searchResult = normalUserUsecase.SearchByEnglish(searchText);
		}catch (NormalUserUsecaseJapaneseNotFoundException e) {
			var targetEn = e.getEnglish();
			request.setAttribute("searchWord", targetEn);
			var nextPage = "/searcherror.jsp";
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
		
		request.setAttribute("searchEn", searchText);
		request.setAttribute("searchJp", searchResult);
		var nextPage = "/resultsearch.jsp";
		var dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		return;
	}
}