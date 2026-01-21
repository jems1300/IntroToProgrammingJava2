import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) {
        TextArea textArea = new TextArea();
        textArea.setText("Hello, world!");
        textArea.setWrapText(true);

        CheckBox checkBox = new CheckBox("Underline Text");

        checkBox.setOnAction(event -> {
            if (checkBox.isSelected()) {
                textArea.getStyleClass().add("underlined-text-area");
            }
            else {
                textArea.getStyleClass().remove("underlined-text-area");
            }
        });

        RadioButton radioButton24 = new RadioButton("Font Size 24");
        RadioButton radioButton32 = new RadioButton("Font Size 32");
        ToggleGroup toggleGroup = new ToggleGroup();
        radioButton24.setToggleGroup(toggleGroup);
        radioButton32.setToggleGroup(toggleGroup);

        radioButton24.setOnAction(event -> {
            if (radioButton24.isSelected()) {
                textArea.setFont(Font.font(24));
            }
        });

        radioButton32.setOnAction(event -> {
            if (radioButton32.isSelected()) {
                textArea.setFont(Font.font(32));
            }
        });

        Slider redSlider = new Slider(0, 255, 0);
        Slider greenSlider = new Slider(0, 255, 0);
        Slider blueSlider = new Slider(0, 255, 0);

        redSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            double red = redSlider.getValue();
            double green = greenSlider.getValue();
            double blue = blueSlider.getValue();

            textArea.setStyle("-fx-text-fill: rgb(" + red + "," + green + "," + blue + ")");
        });

        greenSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            double red = redSlider.getValue();
            double green = greenSlider.getValue();
            double blue = blueSlider.getValue();

            textArea.setStyle("-fx-text-fill: rgb(" + red + "," + green + "," + blue + ")");
        });

        blueSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            double red = redSlider.getValue();
            double green = greenSlider.getValue();
            double blue = blueSlider.getValue();

            textArea.setStyle("-fx-text-fill: rgb(" + red + "," + green + "," + blue + ")");
        });

        redSlider.setMajorTickUnit(15);
        redSlider.setMinorTickCount(5);
        redSlider.setShowTickLabels(false);
        redSlider.setShowTickMarks(true);

        greenSlider.setMajorTickUnit(15);
        greenSlider.setMinorTickCount(5);
        greenSlider.setShowTickLabels(false);
        greenSlider.setShowTickMarks(true);

        blueSlider.setMajorTickUnit(15);
        blueSlider.setMinorTickCount(5);
        blueSlider.setShowTickLabels(false);
        blueSlider.setShowTickMarks(true);

        VBox vBox = new VBox(15, checkBox, radioButton24, radioButton32,
                redSlider, greenSlider, blueSlider, textArea);

        Scene scene = new Scene(vBox, 750, 400);

        scene.getStylesheets().add(this.getClass().getResource("style.css").toExternalForm());

        primaryStage.setScene(scene);
        primaryStage.show();
    }
}