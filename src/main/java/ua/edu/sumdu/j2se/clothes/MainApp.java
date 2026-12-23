package ua.edu.sumdu.j2se.clothes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX interface: adding objects, short list and search by UUID.
 */
public class MainApp extends Application {
    private static final Path FILE = Path.of("input.txt");

    private final Store store = new Store("Мій одяг");
    private final FileStorage storage = new FileStorage();
    private boolean loaded = true;

    private final ComboBox<String> type = new ComboBox<String>();
    private final TextField name = new TextField();
    private final ComboBox<Size> size = new ComboBox<Size>();
    private final TextField price = new TextField();
    private final TextField color = new TextField();
    private final TextField quantity = new TextField("1");
    private final TextField length = new TextField("100");
    private final ComboBox<Sleeve> sleeve = new ComboBox<Sleeve>();
    private final ComboBox<Fit> fit = new ComboBox<Fit>();
    private final CheckBox printed = new CheckBox("є принт");
    private final ListView<String> list = new ListView<String>();
    private final TextField uuidField = new TextField();
    private final TextArea info = new TextArea();
    private final Label message = new Label();

    /**
     * Creates the application.
     */
    public MainApp() {
    }

    /**
     * Builds the window.
     *
     * @param stage main window
     */
    @Override
    public void start(Stage stage) {
        type.getItems().addAll("Pants", "Shirts", "Jeans", "TShirt");
        size.getItems().addAll(Size.values());
        sleeve.getItems().addAll(Sleeve.values());
        fit.getItems().addAll(Fit.values());
        type.setValue("Pants");
        size.setValue(Size.M);
        sleeve.setValue(Sleeve.SHORT);
        fit.setValue(Fit.REGULAR);
        type.setOnAction(event -> updateFields());
        updateFields();

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(6);
        Node[] fields = {type, name, size, price, color, quantity, length, sleeve, fit, printed};
        String[] ids = {"type", "name", "size", "price", "color", "quantity", "length", "sleeve", "fit", "printed"};
        String[] labels = {"Тип", "Назва", "Розмір", "Ціна", "Колір", "Кількість", "Довжина, см", "Рукав", "Крій", "Принт"};
        for (int i = 0; i < fields.length; i++) {
            fields[i].setId(ids[i]);
            form.addRow(i, new Label(labels[i]), fields[i]);
        }
        Button add = new Button("Додати");
        add.setId("add");
        add.setOnAction(event -> addObject());

        Button find = new Button("Знайти");
        find.setId("find");
        find.setOnAction(event -> findObject());
        uuidField.setId("uuid");
        uuidField.setPrefColumnCount(30);
        list.setId("list");
        list.setPrefSize(520, 220);
        info.setId("info");
        info.setEditable(false);
        info.setWrapText(true);
        info.setPrefRowCount(4);
        message.setId("message");

        VBox left = new VBox(8, form, add, message);
        VBox right = new VBox(8, new Label("Колекція"), list, new Label("Пошук за UUID"),
                new HBox(8, uuidField, find), info);
        HBox root = new HBox(16, left, right);
        root.setPadding(new Insets(12));

        load();
        stage.setTitle("Мій одяг");
        stage.setScene(new Scene(root, 860, 480));
        stage.show();
    }

    /**
     * Saves the collection when the window is closed.
     */
    @Override
    public void stop() {
        if (!loaded) {
            return;
        }
        try {
            storage.save(FILE, store);
        } catch (IOException e) {
            showError("Помилка запису input.txt: " + e.getMessage());
        }
    }

    private void load() {
        if (!Files.exists(FILE)) {
            return;
        }
        try {
            storage.load(FILE, store);
            if (storage.getErrors() > 0) {
                Files.copy(FILE, Path.of("input.txt.bak"), StandardCopyOption.REPLACE_EXISTING);
                showError("Пропущено рядків: " + storage.getErrors() + ". Копія: input.txt.bak");
            }
        } catch (IOException e) {
            loaded = false;
            showError("Не вдалося прочитати input.txt: " + e.getMessage());
        }
        refresh();
    }

    private void updateFields() {
        boolean pants = type.getValue().equals("Pants") || type.getValue().equals("Jeans");
        length.setDisable(!pants);
        sleeve.setDisable(pants);
        fit.setDisable(!type.getValue().equals("Jeans"));
        printed.setDisable(!type.getValue().equals("TShirt"));
    }

    private void addObject() {
        try {
            double value = Double.parseDouble(price.getText().trim().replace(',', '.'));
            int amount = Integer.parseInt(quantity.getText().trim());
            StoreItem item = store.addNewClothes(create(value), amount);
            message.setText("Додано.");
            uuidField.setText(item.getClothes().getUuid().toString());
            refresh();
        } catch (NumberFormatException e) {
            message.setText("Помилка: ціна, кількість і довжина мають бути числами.");
        } catch (IllegalArgumentException e) {
            message.setText("Помилка: " + e.getMessage());
        }
    }

    private Clothes create(double value) {
        String title = name.getText();
        String shade = color.getText();
        switch (type.getValue()) {
            case "Pants":
                return new Pants(title, size.getValue(), value, shade, Integer.parseInt(length.getText().trim()));
            case "Jeans":
                return new Jeans(title, size.getValue(), value, shade,
                        Integer.parseInt(length.getText().trim()), fit.getValue());
            case "Shirts":
                return new Shirts(title, size.getValue(), value, shade, sleeve.getValue());
            default:
                return new TShirt(title, size.getValue(), value, shade, sleeve.getValue(), printed.isSelected());
        }
    }

    private void refresh() {
        list.getItems().clear();
        for (StoreItem item : store.getItems()) {
            Clothes clothes = item.getClothes();
            list.getItems().add(clothes.getClass().getSimpleName() + ": " + clothes.getName()
                    + " | UUID: " + clothes.getUuid());
        }
    }

    private void findObject() {
        try {
            StoreItem item = store.findByUuid(UUID.fromString(uuidField.getText().trim()));
            info.setText(item == null ? "Не знайдено." : item.toString());
        } catch (IllegalArgumentException e) {
            info.setText("Помилка: неправильний формат UUID.");
        }
    }

    private void showError(String text) {
        new Alert(Alert.AlertType.ERROR, text).show();
    }

    /**
     * Starts the graphical interface.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}
