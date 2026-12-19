package br.ifrs.escampusCRUD.Model;

import static org.junit.jupiter.api.Assertions.*;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.jupiter.api.Test;

class UsuarioTest {

	@Test
	void testUsuario() {
		
		assertThrows(NullPointerException.class, () -> new Usuario(null, new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "51987654321"));
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI(""), 
				"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "51987654321"), "Todos os campos devem ser preenchidos.");
		
		assertThrows(URISyntaxException.class, () -> new Usuario("Tiago", new URI("sorvete de banana"), 
				"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "51987654321"));
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "51987654321"), "Todos os campos devem ser preenchidos.");
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"tiago_SQLHero@gmail.com", "1234SenhaSegura!", "51987654321"), "E-mail inválido (deve ser o institucional). Ex.: 12345678@aluno.osorio.ifrs.edu.br");
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "!@#$", "51987654321"), "Senha inválida (deve conter no mínimo 8 caracteres, sendo uma letra maiúscula, uma minúscula e um dígito).");
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "!@#$*&¨%", "51987654321"), "Senha inválida (deve conter no mínimo 8 caracteres, sendo uma letra maiúscula, uma minúscula e um dígito).");
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "!@#$*&¨%ABCD", "51987654321"), "Senha inválida (deve conter no mínimo 8 caracteres, sendo uma letra maiúscula, uma minúscula e um dígito).");
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "!@#$*&¨%ABCDabcd", "51987654321"), "Senha inválida (deve conter no mínimo 8 caracteres, sendo uma letra maiúscula, uma minúscula e um dígito).");
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "5um98765quatro321"), "Telefone inválido (deve conter no mínimo 11 caracteres e no máximo de 16 caracteres - sendo todos números.)..");
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "5@#$%98765q321"), "Telefone inválido (deve conter no mínimo 11 caracteres e no máximo de 16 caracteres - sendo todos números.).");
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "123"), "Telefone inválido (deve conter no mínimo 11 caracteres e no máximo de 16 caracteres - sendo todos números.).");
		
		assertThrows(IllegalArgumentException.class, () -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "123456789123456789"), "Telefone inválido (deve conter no mínimo 11 caracteres e no máximo de 16 caracteres - sendo todos números.).");
		
		Usuario u = assertDoesNotThrow(() -> new Usuario("Tiago", new URI("/main/resources/img/user.png"), 
				"08220288@aluno.osorio.ifrs.edu.br", "1234SenhaSegura!", "51987654321"));
		
		assertAll(() -> {
			u.id();
			u.nome();
			u.foto();
			u.emailInstitucional();
			u.senha();
			u.telefone();
		});
	}
}
