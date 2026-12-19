package br.ifrs.escampusCRUD.Model;

import java.net.URI;
import java.util.Objects;
import javafx.scene.image.Image;

public record Produto (int id,
				String nome,
                URI foto,
                String descricao,
                Categoria categoria,
                boolean disponivel,
                Usuario usuario) {
    public Produto {
        Objects.requireNonNull(nome);
        Objects.requireNonNull(categoria);
        Objects.requireNonNull(disponivel);
        Objects.requireNonNull(usuario);
        
        if (nome.isBlank() || foto.toString().isBlank()) throw new IllegalArgumentException("Todos os campos (exceto descrição) devem ser preenchidos.");
        
    }
    
    public Produto(String nome, URI foto, String descricao, Categoria categoria, boolean disponivel, Usuario usuario) {
    	this(0, nome, foto, descricao, categoria, disponivel, usuario);
    }
    
    @Override
    public boolean equals(Object o) {
        return this == o
                || o instanceof Produto produto
                && Objects.equals(id, produto.id);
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
