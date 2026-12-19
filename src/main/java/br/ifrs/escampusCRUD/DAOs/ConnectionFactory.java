package br.ifrs.escampusCRUD.DAOs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	static String login = "postgres";
	static String senha = "postgres";
	static String urlcon = "jdbc:postgresql://localhost:5432/projeto";
	
	public static Connection getConnection() {
		try {
			return DriverManager.getConnection(urlcon, login, senha);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
