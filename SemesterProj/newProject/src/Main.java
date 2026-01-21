import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Main extends Application {
    public static void main(String[] args) {
        launch();
    }

    private Label prompt;
    private Button button1, button2, button3, button4, resetButton;

    @Override
    public void start(Stage stage) {
        prompt = new Label("This is a prompt");
        prompt.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        button1 = new Button("Option 1");
        button2 = new Button("Option 2");
        button3 = new Button("Option 3");
        button4 = new Button("Option 4");

        resetButton = new Button("Would you like to start again");
        resetButton.setVisible(false);

        button1.setStyle("-fx-font-weight: bold;");
        button2.setStyle("-fx-font-weight: bold;");
        button3.setStyle("-fx-font-weight: bold;");
        button4.setStyle("-fx-font-weight: bold;");
        resetButton.setStyle("-fx-font-weight: bold;");

        button1.setMaxSize(300, 300);
        button2.setMaxSize(300, 300);
        button3.setMaxSize(300, 300);
        button4.setMaxSize(300, 300);
        resetButton.setMaxSize(300, 300);

        //        StackPane sPane = new StackPane();
//        sPane.setAlignment(Pos.BOTTOM_CENTER);

        VBox vbox = new VBox(25, prompt, button1, button2,
                button3, button4, resetButton);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(10, 10, 10, 10));
        vbox.setSpacing(25);

        Scene scene = new Scene(vbox, 1280, 720);
        stage.setTitle("Example");
        stage.setScene(scene);
        stage.show();

        prompt1();
    }

    private void prompt1() {
        prompt.setText("This is prompt 1");
        button1.setVisible(true);
        button2.setVisible(true);
        button3.setVisible(true);
        button4.setVisible(true);
        resetButton.setVisible(false);

        button1.setText("This leads to prompt2");
        button2.setText("This leads to prompt3");
        button3.setText("This leads to prompt4");
        button4.setText("This leads to prompt5");

        button1.setOnAction(event -> prompt2());
        button2.setOnAction(event -> prompt3());
        button3.setOnAction(event -> prompt4());
        button4.setOnAction(event -> prompt5());
    }

    private void prompt2() {
        prompt.setText("This is prompt 2");


    }

    private void prompt3(){
        prompt.setText("This is prompt 3");
    }

    private void prompt4() {
        prompt.setText("This is prompt 4");
    }

    private void prompt5() {
        prompt.setText("This is prompt 5");

        button1.setVisible(false);
        button2.setVisible(false);
        button3.setVisible(false);
        button4.setVisible(false);

        resetButton.setVisible(true);
        resetButton.setOnAction(event -> prompt1());
    }
}