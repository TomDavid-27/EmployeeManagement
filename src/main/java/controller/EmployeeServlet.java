package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Department;
import model.Employee;
import repository.DepartmentDAO;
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

		List<Department> departments;

		try {
			departments = DepartmentDAO.getDepartment();
			System.out.println("Department count : " + departments.size());

			for (Department dep : departments) {
				System.out.println(dep.getId() + "-" + dep.getName());
			}
			request.setAttribute("departments", departments);
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("departments", new ArrayList<Department>());
		}
		request.getRequestDispatcher("/add.jsp").forward(request, response);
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
		String departmentIdValue = request.getParameter("department_id");

		try {

			int department_id = Integer.parseInt(departmentIdValue);

			List<Department> departments = DepartmentDAO.getDepartment();

			String departmentName = null;

			for (Department dep : departments) {
				if (dep.getId() == department_id) {
					departmentName = dep.getName();
					break;
				}
			}

			if (departmentName == null) {
				request.setAttribute("error", "Invalid department selected.");
				request.setAttribute("departments", departments);
				request.getRequestDispatcher("/add.jsp").forward(request, response);
				return;
			}

			Employee emp = new Employee();

			emp.setName(name);
			emp.setDob(dob);
			emp.setPosition(position);
			emp.setDepartment(departmentName);
			emp.setDepartment_id(department_id);

			boolean result = EmployeeDAO.addEmployee(emp);

			if (result) {
				response.sendRedirect(request.getContextPath() + "/listEmployee");
				return;
			}

			request.setAttribute("error", "Employee insertion failed or age requirement not met.");

			request.setAttribute("departments", departments);

		} catch (Exception e) {
			e.printStackTrace();

			request.setAttribute("error", "Something went wrong: " + e.getMessage());

			try {
				request.setAttribute("departments", DepartmentDAO.getDepartment());
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

		request.getRequestDispatcher("/add.jsp").forward(request, response);
	}
}