import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;



private Image file, file2;
private ImageView backView;
private VBox vbox;



public class Main extends Application {
    public static void main (String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        vbox = new VBox();

    }
}