package br.ifrs.escampusCRUD.DAOs;

import java.net.URI;
import java.net.URISyntaxException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.ifrs.escampusCRUD.Model.Usuario;

public class UsuarioDAO implements DAO<Usuario> {
  
	@Override
	public boolean insert(Usuario t) {
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pstm = con.prepareStatement("""
						INSERT INTO "Usuario" 
						("Nome", "Foto", "EmailInstitucional", "Senha", "Telefone") 
						VALUES (?, ?, ?, ?, ?)
					"""))
		{
				pstm.setString(1, t.nome());
				pstm.setString(2, t.foto().toString());
				pstm.setString(3, t.emailInstitucional());
				pstm.setString(4, t.senha());
				pstm.setString(5, t.telefone());
				pstm.execute();
				return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Usuario> list(int limit, int offset) {
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pstm = con.prepareStatement("SELECT * FROM \"Usuario\" LIMIT ? OFFSET ?"))
		{
			pstm.setInt(1, limit);
			pstm.setInt(2, offset);
			try (ResultSet resp = pstm.executeQuery()) {
				List<Usuario> usuarios = new ArrayList<Usuario>();
				while (resp.next()) {
					usuarios.add(new Usuario(resp.getInt(1), resp.getString(2), new URI(resp.getString(3)),
						resp.getString(4), resp.getString(5), resp.getString(6)));
				}
				return usuarios;
			} catch (URISyntaxException e) {
				e.printStackTrace();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return List.of();
	}

	@Override
	public boolean update(Usuario t) {
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pstm = con.prepareStatement("""
						UPDATE "Usuario"
						SET "Nome" = ?,
							"Foto" = ?,
							"EmailInstitucional" = ?,
							"Senha" = ?,
							"Telefone" = ? 
						WHERE "ID" = ?
					""")) 
		{
			pstm.setString(1, t.nome());
			pstm.setString(2, t.foto().toString());
			pstm.setString(3, t.emailInstitucional());
			pstm.setString(4, t.senha());
			pstm.setString(5, t.telefone());
			pstm.setInt(6, t.id());
			pstm.execute();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean delete(int id) {
		try (Connection con = ConnectionFactory.getConnection();
			PreparedStatement pstm = con.prepareStatement("DELETE FROM \"Usuario\" WHERE \"ID\" = ?")) {
			pstm.setInt(1, id);
			pstm.execute();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Usuario get(int id) {
		try (Connection con = ConnectionFactory.getConnection();
			PreparedStatement pstm = con.prepareStatement("SELECT * FROM \"Usuario\" WHERE \"ID\" = ?")) {
			pstm.setInt(1, id);
			try (ResultSet resp = pstm.executeQuery()) {
				resp.next();
				return new Usuario(resp.getInt(1), resp.getString(2), new URI(resp.getString(3)),
						resp.getString(4), resp.getString(5), resp.getString(6));
			} catch (URISyntaxException e) {
				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return null;
	}
	
}
