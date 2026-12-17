package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.User;

public class UserDAO {
	
	public static void addUser(User user) throws SQLException {

		String sql = "insert into user (email,password,role) values (?,?,?)";

		try (Connection con = DBConnection.myConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, user.getEmail());
			ps.setString(2, user.getPassword());
			ps.setString(3, user.getRole());

			int row = ps.executeUpdate();

			if (row > 0) {
				System.out.println("Inserted Successfully");
			} else {
				System.out.println("Error");
			}
		}
	}

	public List<User> getUser() throws SQLException, ClassNotFoundException {
		List<User> user = new ArrayList<User>();

		String sql = " select * from user";

		try (Connection con = DBConnection.myConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				User u = new User();
				u.setId(rs.getInt("id"));
				u.setEmail(rs.getString("email"));
				u.setPassword(rs.getString("password"));

				user.add(u);
			}
		}
		return user;
	}

	public Optional<User> login(String email, String password) throws SQLException, ClassNotFoundException {
		String sql = "SELECT id, email, password, role FROM user WHERE email = ? AND password = ?";

		try (Connection con = DBConnection.myConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, email);
			ps.setString(2, password);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					User u = new User();
					u.setId(rs.getInt("id"));
					u.setEmail(rs.getString("email"));
					u.setPassword(rs.getString("password"));
					u.setRole(rs.getString("role"));

					return Optional.of(u);
				}
			}
		}
		return Optional.empty();
	}
}