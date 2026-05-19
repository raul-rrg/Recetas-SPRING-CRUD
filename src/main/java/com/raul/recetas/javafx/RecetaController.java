package com.raul.recetas.javafx;

import com.raul.recetas.exception.GlobalExceptionHandler;
import com.raul.recetas.model.Receta;
import com.raul.recetas.service.RecetaService;
import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.application.Platform;
import javafx.scene.paint.Color;
import javafx.scene.Node;
import javafx.util.Duration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

@Component
public class RecetaController implements Initializable {

    @FXML private TabPane tabPane;
    @FXML private Tab tabFormulario;
    @FXML private Tab tabListado;
    @FXML private Label lblTituloForm;
    @FXML private Label lblEstado;

    @FXML private TableView<Receta> tablaRecetas;
    @FXML private TableColumn<Receta, String> colNombre;
    @FXML private TableColumn<Receta, String> colCategoria;
    @FXML private TableColumn<Receta, String> colDificultad;
    @FXML private TableColumn<Receta, Integer> colTiempo;
    @FXML private TableColumn<Receta, Void> colAcciones;

    @FXML private Button btnCerrar;
    @FXML private Button btnGuardar;
    @FXML private Button btnLimpiar;
    @FXML private Button btnCancelar;
    @FXML private Button btnActualizar;

    @FXML private TextField txtNombre;
    @FXML private TextArea txtDescripcion;
    @FXML private TextField txtIngredientes;
    @FXML private ComboBox<String> cmbCategoria;
    @FXML private ComboBox<String> cmbDificultad;
    @FXML private TextField txtTiempo;

    @Autowired private RecetaService recetaService;
    @Autowired private GlobalExceptionHandler exceptionHandler;

    private Receta recetaSeleccionada;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colDificultad.setCellValueFactory(new PropertyValueFactory<>("dificultad"));
        colTiempo.setCellValueFactory(new PropertyValueFactory<>("tiempoMinutos"));

        configurarColumnaAcciones();

        Color tabColor = Color.web("#1A237E");
        tabFormulario.setGraphic(LucideIcon.notebookPen(14, tabColor));
        tabListado.setGraphic(LucideIcon.scrollText(14, tabColor));

        btnCerrar.setGraphic(LucideIcon.x(12, Color.WHITE));
        btnCerrar.setText("");
        btnGuardar.setGraphic(LucideIcon.save(14, Color.WHITE));
        btnLimpiar.setGraphic(LucideIcon.eraser(14, Color.web("#546E7A")));
        btnCancelar.setGraphic(LucideIcon.x(13, Color.web("#C62828")));

        Node iconoRefresh = LucideIcon.refreshCw(14, Color.web("#1976D2"));
        btnActualizar.setGraphic(iconoRefresh);

        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
            if (oldTab == tabFormulario && recetaSeleccionada != null) {
                limpiarFormulario();
            }
        });

        cmbCategoria.setItems(FXCollections.observableArrayList(
                "DESAYUNO", "COMIDA", "CENA", "POSTRE", "SNACK"
        ));
        cmbDificultad.setItems(FXCollections.observableArrayList(
                "FACIL", "MEDIA", "DIFICIL"
        ));

        cargarRecetas();
    }

    private void configurarColumnaAcciones() {
        colAcciones.setCellFactory(col -> new TableCell<>() {
            private final Button btnEditar = new Button();
            private final Button btnEliminar = new Button();
            private final HBox box = new HBox(6, btnEditar, btnEliminar);

            {
                btnEditar.setGraphic(LucideIcon.edit(15, Color.web("#1565C0")));
                btnEliminar.setGraphic(LucideIcon.trash(15, Color.web("#C62828")));
                btnEditar.getStyleClass().add("btn-edit");
                btnEliminar.getStyleClass().add("btn-delete");
                box.setAlignment(Pos.CENTER);

                btnEditar.setOnAction(e -> irAEditar(getTableView().getItems().get(getIndex())));
                btnEliminar.setOnAction(e -> eliminarReceta(getTableView().getItems().get(getIndex())));
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : box);
            }
        });
    }

    private void irAEditar(Receta receta) {
        recetaSeleccionada = receta;
        mostrarEnFormulario(receta);
        lblTituloForm.setText("Editar Receta");
        tabFormulario.setText(" Editar Receta ");
        btnCancelar.setVisible(true);
        btnCancelar.setManaged(true);
        tabPane.getSelectionModel().select(tabFormulario);
    }

    @FXML
    public void cancelarEdicion() {
        limpiarFormulario();
        tabPane.getSelectionModel().select(tabListado);
    }

    @FXML
    public void guardarReceta() {
        try {
            // Separamos los ingredientes por coma y limpiamos espacios en blanco
            String[] ingredientesSeparados = txtIngredientes.getText().split(",");
            List<String> ingredientes = new ArrayList<>();
            for (String ingrediente : ingredientesSeparados) {
                String ingredienteLimpio = ingrediente.trim();
                if (!ingredienteLimpio.isEmpty()) {
                    ingredientes.add(ingredienteLimpio);
                }
            }

            if (recetaSeleccionada != null) {
                Receta datos = new Receta();
                datos.setNombre(txtNombre.getText());
                datos.setDescripcion(txtDescripcion.getText());
                datos.setIngredientes(ingredientes);
                datos.setCategoria(cmbCategoria.getValue());
                datos.setDificultad(cmbDificultad.getValue());
                datos.setTiempoMinutos(Integer.parseInt(txtTiempo.getText()));
                recetaService.actualizar(recetaSeleccionada.getId(), datos);
                mostrarEstado("Receta actualizada correctamente.", false);
            } else {
                Receta nueva = new Receta();
                nueva.setNombre(txtNombre.getText());
                nueva.setDescripcion(txtDescripcion.getText());
                nueva.setIngredientes(ingredientes);
                nueva.setCategoria(cmbCategoria.getValue());
                nueva.setDificultad(cmbDificultad.getValue());
                nueva.setTiempoMinutos(Integer.parseInt(txtTiempo.getText()));
                recetaService.crear(nueva);
                mostrarEstado("Receta creada correctamente.", false);
            }

            limpiarFormulario();
            cargarRecetas();
            tabPane.getSelectionModel().selectLast();

        } catch (NumberFormatException e) {
            mostrarEstado("El tiempo debe ser un número entero.", true);
        } catch (Exception e) {
            mostrarEstado(exceptionHandler.manejar(e), true);
        }
    }

    private void eliminarReceta(Receta receta) {
        try {
            recetaService.eliminar(receta.getId());
            cargarRecetas();
            mostrarEstado("Receta eliminada.", false);
        } catch (Exception e) {
            mostrarEstado(exceptionHandler.manejar(e), true);
        }
    }

    @FXML
    public void limpiarFormulario() {
        txtNombre.clear();
        txtDescripcion.clear();
        txtIngredientes.clear();
        cmbCategoria.setValue(null);
        cmbDificultad.setValue(null);
        txtTiempo.clear();
        recetaSeleccionada = null;
        lblTituloForm.setText("Nueva Receta");
        tabFormulario.setText(" Nueva Receta ");
        btnCancelar.setVisible(false);
        btnCancelar.setManaged(false);
    }

    @FXML
    public void cerrarAplicacion() {
        Platform.exit();
    }

    @FXML
    public void cargarRecetas() {
        Node iconoBoton = btnActualizar.getGraphic();
        if (iconoBoton != null) {
            RotateTransition animacionGiro = new RotateTransition(Duration.millis(500), iconoBoton);
            animacionGiro.setByAngle(360);
            animacionGiro.setCycleCount(1);
            animacionGiro.play();
        }
        try {
            tablaRecetas.setItems(FXCollections.observableArrayList(recetaService.listarTodas()));
        } catch (Exception e) {
            mostrarEstado(exceptionHandler.manejar(e), true);
        }
    }

    private void mostrarEnFormulario(Receta receta) {
        txtNombre.setText(receta.getNombre());
        txtDescripcion.setText(receta.getDescripcion());
        txtIngredientes.setText(receta.getIngredientes() != null
                ? String.join(", ", receta.getIngredientes()) : "");
        cmbCategoria.setValue(receta.getCategoria());
        cmbDificultad.setValue(receta.getDificultad());
        txtTiempo.setText(receta.getTiempoMinutos() != null
                ? receta.getTiempoMinutos().toString() : "");
    }

    private void mostrarEstado(String mensaje, boolean esError) {
        lblEstado.setText("  " + mensaje);
        lblEstado.getStyleClass().removeAll("status-ok", "status-error");
        lblEstado.getStyleClass().add(esError ? "status-error" : "status-ok");

        PauseTransition pausa = new PauseTransition(Duration.seconds(4));
        pausa.setOnFinished(e -> {
            lblEstado.setText("");
            lblEstado.getStyleClass().removeAll("status-ok", "status-error");
        });
        pausa.play();
    }
}
