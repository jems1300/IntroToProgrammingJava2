import javafx.application.Application;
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

    @Override
    public void start(Stage stage) {
        Label label1 = new Label("The consequences of the industrial revolution and\n " +
                "it's consequences have been disastrous for the human race"); // <- Placeholders
        Button button1 = new Button("This does nothing, go ahead and click it");
        Label label2 = new Label("Are you really that stupid");
        VBox vbox = new VBox(50, label1, button1, label2);
        vbox.setAlignment(Pos.CENTER);
        label2.setAlignment(Pos.BASELINE_CENTER);


        Scene scene = new Scene(vbox, 850, 850);
        stage.setScene(scene);
        stage.setTitle("Bogaloo");
        stage.show();

    }// I'm missing something
}