package br.ifrs.escampusCRUD.DAOs;

import static org.junit.jupiter.api.Assertions.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import br.ifrs.escampusCRUD.Model.Usuario;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UsuarioDAOTest {
	
	static int index;
	
	@Test
	@Order(1)
	void testInsert() {
		UsuarioDAO usuarioDAO = new UsuarioDAO();
		try {
			assertTrue(usuarioDAO.insert(new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
					"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "51987654321")));
		} catch (URISyntaxException e) {
			e.printStackTrace();
		}
	}
	

	@Test
	@Order(2)
	void testList() {
		UsuarioDAO usuarioDAO = new UsuarioDAO();
		assertEquals(1, usuarioDAO.list(99, 0).size());
		List<Usuario> x =  usuarioDAO.list(1, 0);
		index = x.getFirst().id();
	}
	

	@Test
	@Order(3)
	void testUpdate() {
		UsuarioDAO usuarioDAO = new UsuarioDAO();
		try {
			assertTrue(usuarioDAO.update(new Usuario(index, "Marcelo", new URI("/main/resources/img/user.png"), 
						"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "51987654321")));
		} catch (URISyntaxException e) {
			e.printStackTrace();
		}
	}
	
	@Test
	@Order(4)
	void testGet() {
		try {
			Usuario usuario = new Usuario(index, "Marcelo", new URI("/main/resources/img/user.png"), 
					"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "51987654321");

			UsuarioDAO usuarioDAO = new UsuarioDAO();
			assertEquals(usuario, usuarioDAO.get(index));
			
		} catch (URISyntaxException e) {
			e.printStackTrace();
		}
	}
	
	@Test
	@Order(5)
	void testDelete() {
		UsuarioDAO usuarioDAO = new UsuarioDAO();
		assertTrue(usuarioDAO.delete(index));
	}
}
