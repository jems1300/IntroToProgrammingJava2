import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application { // Extend Application

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) { // Override start method
        Label label1 = new Label("This is the first label.");
        Label label2 = new Label("T his is the second label.");
        Label label3 = new Label("This is the third label.");
        Label label4 = new Label("This is the fourth label");

        GridPane gridPane = new GridPane();
        gridPane.add(label1, 0, 0);
        gridPane.add(label2, 1, 0);
        gridPane.add(label3, 0, 1);
        gridPane.add(label4, 1, 1);

        gridPane.setPadding(new Insets(10, 10, 10, 10));

        Scene scene = new Scene(gridPane, 300, 300);

        stage.setScene(scene);
        stage.setTitle("GridPane Demo");
        stage.show();
    }
}

