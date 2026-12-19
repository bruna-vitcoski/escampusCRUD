package br.ifrs.escampusCRUD.DAOs;

import java.net.URI;
import java.net.URISyntaxException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import br.ifrs.escampusCRUD.Model.Produto;
import br.ifrs.escampusCRUD.Model.Usuario;
import br.ifrs.escampusCRUD.Model.Categoria;

public class ProdutoDAO implements DAO<Produto> {
    private ObservableList <Produto> produtos = FXCollections.observableArrayList();
    
    @Override
    public boolean insert(Produto t) {
    	try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pstm = con.prepareStatement("""
						INSERT INTO "Produto" 
						("Nome", "Foto", "Descricao", "Categoria", "Disponivel", "Usuario") 
						VALUES (?, ?, ?, ?, ?, ?)
					"""))
		{
				pstm.setString(1, t.nome());
				pstm.setString(2, t.foto().toString());
				pstm.setString(3, t.descricao());
				pstm.setString(4, t.categoria().descricao());
				pstm.setBoolean(5, t.disponivel());
				pstm.setInt(6, t.usuario().id());
				pstm.execute();
				return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
    }

	@Override
	public Produto get(int id) {
		try (Connection con = ConnectionFactory.getConnection();
			PreparedStatement pstm = con.prepareStatement("SELECT * FROM \"Produto\" WHERE \"ID\" = ?")) {
			pstm.setInt(1, id);
			try (ResultSet resp = pstm.executeQuery()) {
				UsuarioDAO usuarioDAO = new UsuarioDAO();
				resp.next();
				return new Produto(resp.getInt(1), resp.getString(2), new URI(resp.getString(3)),
						resp.getString(4), Categoria.valueOf(resp.getString(5)), resp.getBoolean(6), usuarioDAO.get(resp.getInt(7)));
			} catch (URISyntaxException e) {
				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		} 
		return null;
	}

	@Override
	public List<Produto> list(int limit, int offset) {
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pstm = con.prepareStatement("SELECT * FROM \"Produto\" LIMIT ? OFFSET ?"))
		{
			pstm.setInt(1, limit);
			pstm.setInt(2, offset);
			try (ResultSet resp = pstm.executeQuery()) {
				List<Produto> produtos = new ArrayList<Produto>();
				UsuarioDAO usuarioDAO = new UsuarioDAO();
				while (resp.next()) {
					produtos.add(new Produto(resp.getInt(1), resp.getString(2), new URI(resp.getString(3)),
						resp.getString(4), Categoria.toCategoria(resp.getString(5)), resp.getBoolean(6), usuarioDAO.get(resp.getInt(7))));
				}
				return produtos;
			} catch (URISyntaxException e) {
				e.printStackTrace();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return List.of();
	}
	
	@Override
	public boolean update(Produto t) {
		try (Connection con = ConnectionFactory.getConnection();
				PreparedStatement pstm = con.prepareStatement("""
						UPDATE "Produto"
						SET "Nome" = ?,
							"Foto" = ?,
							"Descricao" = ?,
							"Categoria" = ?,
							"Disponivel" = ?,
							"Usuario" = ? 
						WHERE "ID" = ?
					""")) 
		{
			pstm.setString(1, t.nome());
			pstm.setString(2, t.foto().toString());
			pstm.setString(3, t.descricao());
			pstm.setString(4, t.categoria().descricao());
			pstm.setBoolean(5, t.disponivel());
			pstm.setInt(6, t.usuario().id());
			pstm.setInt(7, t.id());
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
			PreparedStatement pstm = con.prepareStatement("DELETE FROM \"Produto\" WHERE \"ID\" = ?")) {
			pstm.setInt(1, id);
			pstm.execute();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}
