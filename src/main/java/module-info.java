module br.ifrs.escampusCRUD {
    requires javafx.controls;
    requires javafx.fxml;
	requires java.sql;
	requires javafx.graphics;
	requires javafx.base;
	requires org.controlsfx.controls;
		
    opens br.ifrs.escampusCRUD to javafx.fxml,br.ifrs.escampusCRUD.Controllers.UsuarioController;
    opens br.ifrs.escampusCRUD.Controllers to javafx.fxml,javafx.base;
    
    exports br.ifrs.escampusCRUD.Controllers;
    exports br.ifrs.escampusCRUD;
}
