package br.ifrs.escampusCRUD.Model;

import java.net.URI;
import java.util.Objects;
import java.util.regex.Pattern;

public record Usuario (int id,
				String nome,
                URI foto,
                String emailInstitucional,
                String senha,
                String telefone) {
    public Usuario {
        Objects.requireNonNull(nome);
        Objects.requireNonNull(foto);
        Objects.requireNonNull(emailInstitucional);
        Objects.requireNonNull(senha);
        Objects.requireNonNull(telefone);
        
        if (nome.isBlank() || foto.toString().isBlank() || emailInstitucional.isBlank() || senha.isBlank() || telefone.isBlank()) throw new IllegalArgumentException("Todos os campos devem ser preenchidos.");
        // Aceito somente o e-mail institucional (num. de matrícula, padrão IFRS)
        if (!Pattern.compile("^[0-9]+@aluno.osorio.ifrs.edu.br$").matcher(emailInstitucional).matches()) { 
            throw new IllegalArgumentException("E-mail inválido (deve ser o institucional). Ex.: 12345678@aluno.osorio.ifrs.edu.br");
        }
        if (senha.length() < 8 || !senha.matches(".*[A-Z].*") || !senha.matches(".*[a-z].*") || !senha.matches(".*\\d.*")) {
            throw new IllegalArgumentException("Senha inválida (deve conter no mínimo 8 caracteres, sendo uma letra maiúscula, uma minúscula e um dígito).");
        }
        if (telefone.length() < 11 || telefone.length() > 16 ||!telefone.matches("\\d+")) {
            throw new IllegalArgumentException("Telefone inválido (deve conter no mínimo 11 caracteres"
            		+ " e no máximo de 16 caracteres - sendo todos números.).");
        }
    }
    
    public Usuario(String nome, URI foto, String emailInstitucional, String senha, String telefone) {
    	this(0, nome, foto, emailInstitucional, senha, telefone);
    }
       
    @Override
    public boolean equals(Object o) {
        return this == o
                || o instanceof Usuario usuario
                && Objects.equals(id, usuario.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
    
    @Override
    public String toString() {
        return nome;
    }
}
