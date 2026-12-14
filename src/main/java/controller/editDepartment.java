package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jdk.jfr.Description;
import model.Department;
import model.Employee;
import repository.DepartmentDAO;
import repository.EmployeeDAO;

/**
 * Servlet implementation class editDepartment
 */
@WebServlet("/editDepartment")
public class editDepartment extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public editDepartment() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));

		DepartmentDAO repo = new DepartmentDAO();

		try {
			Department dep = repo.getByDepartmentId(id);

			if (dep != null) {
				request.setAttribute("dep", dep);
				request.getRequestDispatcher("/department/editDepartment.jsp").forward(request, response);
			} else {
				response.sendRedirect(request.getContextPath() + "/listDepartment");
			}

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String description = request.getParameter("description");

		Department dep = new Department();

		dep.setId(id);
		dep.setName(name);
		dep.setDescription(description);

		DepartmentDAO repo = new DepartmentDAO();

		try {
			boolean result = repo.updateDepartment(dep);

			if (result) {
				response.sendRedirect(request.getContextPath() + "/listDepartment");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
