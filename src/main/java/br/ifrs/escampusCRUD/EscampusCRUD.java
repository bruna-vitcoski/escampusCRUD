package br.ifrs.escampusCRUD;

import java.net.URL;
import java.util.ResourceBundle;

import br.ifrs.escampusCRUD.DAOs.ProdutoDAO;
import br.ifrs.escampusCRUD.DAOs.UsuarioDAO;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class EscampusCRUD extends Application {

    public static UsuarioDAO usuarios = new UsuarioDAO();
    public static ProdutoDAO produtos = new ProdutoDAO();
    
    
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass()
            .getResource("fxml/Escampus.fxml"));
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass()
            .getResource("styles/Styles.css").toExternalForm());
        stage.setTitle("Escampus");
        stage.setScene(scene);
        stage.show();
    }	
    
    
    public static void main(String[] args) {
        launch(args);
    }
}
