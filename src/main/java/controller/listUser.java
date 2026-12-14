package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Department;
import model.User;
import repository.DepartmentDAO;
import repository.UserDAO;

/**
 * Servlet implementation class listUser
 */
@WebServlet("/listUser")
public class listUser extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public listUser() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
//		UserDAO repo = new UserDAO();
//
//		try {
//
//			List<User> departments = repo.getUser();
//
//			request.setAttribute("Users", users);
//
//			request.getRequestDispatcher("/department/departmentList.jsp").forward(request, response);
//
//		} catch (SQLException e) {
//
//			e.printStackTrace();
//
//		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
