package br.ifrs.escampusCRUD.Controllers;

import javafx.fxml.FXML;

public class EscampusController {
	
	@FXML
	private ProdutoController produtoController;
	
	@FXML
	private void abaProduto() {
		produtoController.atualizarUsuarioBox();
	}
}
