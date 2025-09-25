package com.app.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyHobbies extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=utf-8;");
		System.out.println("응답");
		/*
		 * PrintWriter out = response.getWriter(); String hobbies =
		 * request.getParameter("memberHobby"); out.append(hobbies);
		 */
		String hobbies = "", hobbies2 = "", hobbies3 = "";
		PrintWriter out = response.getWriter();
		hobbies = request.getParameter("memberHobby1");
		hobbies2 = request.getParameter("memberHobby2");
		hobbies3 = request.getParameter("memberHobby3");
		out.append("취미 :");
		if(hobbies != null) {
			out.append(hobbies+" ");
		}
		if(hobbies2 != null) {
			out.append(hobbies2+" ");
		}		
		if(hobbies3 != null) {
			out.append(hobbies3 + "");
		}	

	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
