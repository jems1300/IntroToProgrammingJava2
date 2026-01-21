import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        Line myLine = new Line(0, 0, 250, 250);

        Pane myPane = new Pane();
        myPane.getChildren().add(myLine);

        Scene scene = new Scene(myPane, 500, 500);

        stage.setScene(scene);
        stage.show();

        Color myColor = new Color(0.0, 1.0, 1.0);

    }
}