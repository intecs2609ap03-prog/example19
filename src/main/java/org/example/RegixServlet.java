package org.example;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import domains.common.LocalEnvDbConfig;
import domains.dictionary.DictionaryList;
import domains.usecases.NormalUserUsecase;

@WebServlet("/RegixServlet")
public class RegixServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		var dbConfig = LocalEnvDbConfig.getInstance();
		var normalUserUsecase = NormalUserUsecase.getInstance(dbConfig);
		
		request.setCharacterEncoding("UTF-8");
		var searchText = request.getParameter("searchText");
		if (searchText == null) searchText = "";
		var dictionaries = (DictionaryList)null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dictionaries = normalUserUsecase.SearchDictionariesByEnglish(searchText);
		}catch(Exception e) {
			request.setAttribute("message", e.toString());
			var nextPage = "/unknownerror.jsp";
			var dispatcher = request.getRequestDispatcher(nextPage);
			dispatcher.forward(request, response);
			return;
		}
		
		request.setAttribute("dictionaries", dictionaries);
		
		var nextPath = "/resultsearchregix.jsp";
		var dispatcher = request.getRequestDispatcher(nextPath);
		dispatcher.forward(request, response);
	}
}
