package br.ifrs.escampusCRUD.Model;

public enum Categoria {
    ELETRONICOS("Eletrônicos"),
    LIVROS("Livros"),
    DECORACAO("Decoração");
    
    private final String descricao;
    
    Categoria (String descricao) {
        this.descricao = descricao;
    }
    
    public static Categoria toCategoria(String descricao) {
    	switch(descricao) {
    	case "Eletrônicos": return ELETRONICOS;
    	case "Livros":	return LIVROS;
    	case "Decoração": return DECORACAO;
    	default:
    		throw new IllegalArgumentException("Categoria inválida!");
    	}
    }
    
    public String descricao() {
        return this.descricao;
    }
}
