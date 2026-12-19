package br.ifrs.escampusCRUD.Controllers;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import org.controlsfx.control.SearchableComboBox;

import br.ifrs.escampusCRUD.EscampusCRUD;
import br.ifrs.escampusCRUD.Model.Categoria;
import br.ifrs.escampusCRUD.Model.Produto;
import br.ifrs.escampusCRUD.Model.Usuario;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;

public class ProdutoController implements Initializable {

    @FXML
    private ListView<Produto> listView;
    @FXML
    private TextField buscaProduto;
    @FXML
    private TextField nome;
    @FXML
    private ImageView foto;
    @FXML
    private TextField descricao;
    @FXML
    private ComboBox<Categoria> categoriaBox;
    @FXML
    private CheckBox disponibilidade;
    @FXML
    private SearchableComboBox<Usuario> usuarioBox;
    @FXML
    private Button botaoNovo;
    @FXML
    private Button botaoAtualizar;
    @FXML
    private Button botaoExcluir;
    
    private final BooleanProperty modificado = new SimpleBooleanProperty(false);
    private Produto produtoSelecionado;
    private ChangeListener<Produto> produtoChangeListener;
    private ChangeListener<String> buscaChangeListener;
    private FilteredList<Produto> filteredList = new FilteredList<Produto>(FXCollections.observableArrayList(EscampusCRUD.produtos.list(99, 0)));

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listView.getSelectionModel().selectedItemProperty().addListener(
        produtoChangeListener = (observable, oldValue, newValue) -> {
            // newValue pode ser nulo se não houver nada selecionado
            produtoSelecionado = newValue;
            modificado.set(false);
            if (newValue != null) {
                // Altera controls de acordo com o Produto selecionado
                nome.setText(produtoSelecionado.nome());
                try {
                    foto.setImage(new Image(produtoSelecionado.foto().toURL().toExternalForm()));
					foto.setPreserveRatio(false);
		            foto.setFitWidth(64);
		            foto.setFitHeight(64);
				} catch (MalformedURLException e) {
					 throw new RuntimeException();
				}
                descricao.setText(produtoSelecionado.descricao());
                categoriaBox.setValue(produtoSelecionado.categoria());
                disponibilidade.setSelected(produtoSelecionado.disponivel());
                usuarioBox.setValue(produtoSelecionado.usuario());
            } else {
                nome.setText("");
                foto.setImage(new Image(EscampusCRUD.class.getResource("img/product.png").toExternalForm()));
                descricao.setText("");
                categoriaBox.setValue(null);
                disponibilidade.setSelected(false);
                usuarioBox.setValue(null);
            }
        });
        
        // Usa lista ordenada alfabeticamente
        gerarLista();
        
        // Pesquisa produtos na lista
        buscaProduto.textProperty().addListener(
        buscaChangeListener = (observable, oldValue, newValue) -> {
        	filteredList.setPredicate(produto -> {
        		if (newValue.isBlank()) return true;
        		if (produto.nome().toLowerCase().contains(newValue.toLowerCase())) return true;
        		return false;
        	});
        	gerarLista(filteredList);
        });
        
        // Não permite remoção caso não esteja selecionado um produto
        botaoExcluir.disableProperty().bind(
            listView.getSelectionModel().selectedItemProperty().isNull());
        
        // Não permite criação caso um produto já esteja selecionado
        botaoNovo.disableProperty().bind(
            listView.getSelectionModel().selectedItemProperty().isNotNull());
        
        // Não permite atualização caso não esteja selecionado um produto ou campos não tenham sido modificados
        botaoAtualizar.disableProperty().bind(
            listView.getSelectionModel().selectedItemProperty().isNull()
               .or(modificado.not()));
        
        // Insere valores nas ComboBoxes
        categoriaBox.setItems(FXCollections.observableArrayList(Categoria.values()));
        atualizarUsuarioBox(); 
    }
    
    public void atualizarUsuarioBox() {
    	usuarioBox.setItems(FXCollections.observableArrayList());
        usuarioBox.setItems(FXCollections.observableArrayList(EscampusCRUD.usuarios.list(99, 0)));
        if (produtoSelecionado != null) usuarioBox.setValue(produtoSelecionado.usuario());
     // Desabilita usuarioBox caso não existam Usuários registrados
        usuarioBox.disableProperty().bind(
            Bindings.isEmpty(usuarioBox.getItems()));
    }
    
    private void gerarLista() {
    	buscaProduto.setText("");
    	filteredList = new FilteredList<Produto>(FXCollections.observableArrayList(EscampusCRUD.produtos.list(99, 0)));
    	gerarLista(filteredList);
	}
    
    private void gerarLista(FilteredList<Produto> filteredList) {
    	SortedList<Produto> sortedList = new SortedList<Produto>(filteredList);
        sortedList.setComparator((p1, p2) -> {
            return p1.nome().compareToIgnoreCase(p2.nome());
        });
        listView.setItems(sortedList);
	} 

    @FXML
    private void novo(ActionEvent event) {
        try {
            Produto produto = new Produto(nome.getText(), new URI(foto.getImage().getUrl()), descricao.getText(), categoriaBox.getValue(), disponibilidade.selectedProperty().get(), usuarioBox.getValue());  
            EscampusCRUD.produtos.insert(produto);
            gerarLista();
            listView.getSelectionModel().select(produto);
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.CLOSE);
            alert.showAndWait();
        } catch (NullPointerException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Categoria e Usuário são campos obrigatórios.", ButtonType.CLOSE);
            alert.showAndWait();
        } catch (URISyntaxException e) {
			throw new RuntimeException();
		}
    }

    @FXML
    private void atualizar(ActionEvent event) {
        try {
            Produto produto = new Produto(listView.getSelectionModel().getSelectedItem().id(),
            		nome.getText(),
            		new URI(foto.getImage().getUrl()),
            		descricao.getText(),
            		categoriaBox.getValue(),
            		disponibilidade.selectedProperty().get(),
            		usuarioBox.getValue());  
            EscampusCRUD.produtos.update(produto);
            gerarLista();
            listView.getSelectionModel().select(produto);
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, e.getMessage(), ButtonType.CLOSE);
            alert.showAndWait();
        } catch (NullPointerException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Categoria e Usuário são campos obrigatórios.", ButtonType.CLOSE);
            alert.showAndWait();
        } catch (URISyntaxException e) {
        	throw new RuntimeException();
		} finally {
            modificado.set(false);
        }
    }

    @FXML
    private void excluir(ActionEvent event) {
    	Alert alert = new Alert(Alert.AlertType.WARNING, "Deseja mesmo excluir o produto?", ButtonType.NO, ButtonType.YES);
        if (alert.showAndWait().get() == ButtonType.YES) {
        	EscampusCRUD.produtos.delete(produtoSelecionado.id());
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
            foto.setImage(new Image(EscampusCRUD.class.getResource("img/product.png").toExternalForm()));
        } finally {
            modificado.set(true);
        }
    }

    @FXML
    private void foiModificado(Event event) {
        modificado.set(true);
    }
    
}
