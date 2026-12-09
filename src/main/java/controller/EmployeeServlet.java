package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Employee;
import repository.EmployeeDAO;

/**
 * Servlet implementation class EmployeeServlet
 */
@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public EmployeeServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

	/**
	 * @throws IOException
	 * @throws ServletException
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {

		String name = request.getParameter("name");
		String dob = request.getParameter("dob");
		String position = request.getParameter("position");
		String department = request.getParameter("department");

		Employee emp = new Employee();

		emp.setName(name);
		emp.setDob(dob);
		emp.setPosition(position);
		emp.setDepartment(department);

		EmployeeDAO repo = new EmployeeDAO();

		try {

			boolean result = repo.addEmployee(emp);

			if (result) {

				response.sendRedirect(request.getContextPath() + "/listEmployee");

			} else {

				request.setAttribute("error", "Employee must be 18 or older.");

				request.getRequestDispatcher("/add.jsp").forward(request, response);
			}

		} catch (SQLException e) {

			e.printStackTrace();

			request.getRequestDispatcher("/add.jsp").forward(request, response);
		}
	}
}
