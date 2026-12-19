package br.ifrs.escampusCRUD.Controllers;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import br.ifrs.escampusCRUD.EscampusCRUD;
import br.ifrs.escampusCRUD.Model.Produto;
import br.ifrs.escampusCRUD.Model.Usuario;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;

public class UsuarioController implements Initializable {
	
    @FXML
    private ListView<Usuario> listView;
    @FXML
    private TextField buscaUsuario;
    @FXML
    private TextField nome;
    @FXML
    private TextField email;
    @FXML
    private TextField telefone;
    @FXML
    private PasswordField senha;
    @FXML
    private ImageView foto;
    @FXML
    private Button botaoNovo;
    @FXML
    private Button botaoAtualizar;
    @FXML
    private Button botaoExcluir;
    
    private final BooleanProperty modificado = new SimpleBooleanProperty(false);
    private Usuario usuarioSelecionado;
    @SuppressWarnings("unused")
	private ChangeListener<Usuario> usuarioChangeListener;
    private ChangeListener<String> buscaChangeListener;
    private FilteredList<Usuario> filteredList = new FilteredList<Usuario>(FXCollections.observableArrayList(EscampusCRUD.usuarios.list(99, 0)));
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listView.getSelectionModel().selectedItemProperty().addListener(
        usuarioChangeListener = (observable, oldValue, newValue) -> {
            // newValue pode ser nulo se não houver nada selecionado
            usuarioSelecionado = newValue;
            modificado.set(false);
            if (newValue != null) {
                nome.setText(usuarioSelecionado.nome());
                try {
					foto.setImage(new Image(usuarioSelecionado.foto().toURL().toExternalForm()));
					foto.setPreserveRatio(false);
		            foto.setFitWidth(64);
		            foto.setFitHeight(64);
				} catch (MalformedURLException e) {
					 throw new RuntimeException();
				}
                
                email.setText(usuarioSelecionado.emailInstitucional());
                senha.setText(usuarioSelecionado.senha());
                telefone.setText(usuarioSelecionado.telefone());
                
            } else {
                nome.setText("");
                foto.setImage(new Image(EscampusCRUD.class.getResource("img/user.png").toExternalForm()));
                email.setText("");
                senha.setText("");
                telefone.setText("");
            }
        });
        
        // Usa lista ordenada alfabeticamente
        gerarLista();
        
        // Pesquisa usuarios na lista
        buscaUsuario.textProperty().addListener(
        buscaChangeListener = (observable, oldValue, newValue) -> {
        	filteredList.setPredicate(usuario -> {
        		if (newValue.isBlank()) return true;
        		if (usuario.nome().toLowerCase().contains(newValue.toLowerCase())) return true;
        		return false;
        	});
        	gerarLista(filteredList);
        });
        
        // Não permite remoção caso não esteja selecionado um usuário
        botaoExcluir.disableProperty().bind(
            listView.getSelectionModel().selectedItemProperty().isNull());
        
        // Não permite criação caso um usuário já esteja selecionado
        botaoNovo.disableProperty().bind(
            listView.getSelectionModel().selectedItemProperty().isNotNull());
        
        // Não permite atualização caso não esteja selecionado um usuário ou campos não tenham sido modificados
        botaoAtualizar.disableProperty().bind(
            listView.getSelectionModel().selectedItemProperty().isNull()
               .or(modificado.not()));
    }
    
    private void gerarLista() {
    	buscaUsuario.setText("");
    	filteredList = new FilteredList<Usuario>(FXCollections.observableArrayList(EscampusCRUD.usuarios.list(99, 0)));
    	gerarLista(filteredList);
	}
    
    
    private void gerarLista(FilteredList<Usuario> filteredList) {
    	SortedList<Usuario> sortedList = new SortedList<Usuario>(filteredList);
        sortedList.setComparator((p1, p2) -> {
            return p1.nome().compareToIgnoreCase(p2.nome());
        });
        listView.setItems(sortedList);
	} 
    
    @FXML
    private void novo(ActionEvent event) {
        try {
            Usuario usuario = new Usuario(nome.getText(), new URI(foto.getImage().getUrl()), email.getText(), senha.getText(), telefone.getText());  
            if (!EscampusCRUD.usuarios.insert(usuario)) throw new SQLException();
            listView.getSelectionModel().select(usuario);
            gerarLista();
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.CLOSE);
            alert.showAndWait();
        } catch (URISyntaxException e) {
			throw new RuntimeException();
		} catch (SQLException e) {
			Alert alert = new Alert(Alert.AlertType.ERROR, "Um usuário com esse e-mail já foi cadastrado.", ButtonType.CLOSE);
            alert.showAndWait();
		} 
    }

    @FXML
    private void atualizar(ActionEvent event) {
        try {
            Usuario usuario = new Usuario(listView.getSelectionModel().getSelectedItem().id(), 
            		nome.getText(), 
            		new URI(foto.getImage().getUrl()), 
            		email.getText(), 
            		senha.getText(), 
            		telefone.getText());  
            EscampusCRUD.usuarios.update(usuario);
            gerarLista();
            //caso mude o nome
            listView.getSelectionModel().select(usuario);
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.CLOSE);
            alert.showAndWait();
        } catch (URISyntaxException e) {
			throw new RuntimeException();
		} finally {
            modificado.set(false);
        }
    }

    @FXML
    private void excluir(ActionEvent event) {
    	if (EscampusCRUD.produtos.list(99, 0).stream()
    			.anyMatch(produto -> produto.usuario().equals(usuarioSelecionado))) {
    		Alert alert = new Alert(Alert.AlertType.ERROR, "Não é possível excluir usuários que possuem produtos.", ButtonType.OK);
    		alert.show();
    		return;
    	}
    	Alert alert = new Alert(Alert.AlertType.WARNING, "Deseja mesmo excluir o usuário?", ButtonType.NO, ButtonType.YES);
        if (alert.showAndWait().get() == ButtonType.YES) {
        	EscampusCRUD.usuarios.delete(usuarioSelecionado.id());
        	gerarLista();
        }
    }

    @FXML
    private void inserirFoto(MouseEvent event) {
        FileChooser fileChooser = new FileChooser();
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg");
        fileChooser.getExtensionFilters().add(extFilter);
        File file = fileChooser.showOpenDialog(foto.getScene().getWindow());
        try {
            foto.setImage(new Image(file.toURI().toString()));
            foto.setPreserveRatio(false);
            foto.setFitWidth(64);
            foto.setFitHeight(64);
        } catch (NullPointerException e) { // caso a janela de escolher imagem seja fechada
            foto.setImage(new Image(EscampusCRUD.class.getResource("img/user.png").toExternalForm()));
        } finally {
            modificado.set(true);
        }
    }

    @FXML
    private void foiModificado(KeyEvent event) {
        modificado.set(true);
    }
    
}
