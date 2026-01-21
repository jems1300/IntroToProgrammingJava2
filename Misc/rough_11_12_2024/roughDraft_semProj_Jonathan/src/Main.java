import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch();

    }

    @Override
    public void start(Stage stage) {
        Image file1 = new Image("file:placeholder.png"); //<Replace this when done
        ImageView myView = new ImageView(file1);

        Image file2 = new Image("file:placeholder2.png");
        ImageView myView2 = new ImageView(file2);

        Button button = new Button("Choice 1" );
        // Something after this
    }
    //Objective, figure out how to
}