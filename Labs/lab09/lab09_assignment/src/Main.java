import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        Image myImage = new Image("file:man and dog.png");
        ImageView myIV = new ImageView(myImage);

        myIV.setPreserveRatio(true);
        myIV.setFitHeight(400);

        GridPane myPane = new GridPane();
        myPane.add(myIV, 0, 0);
        myPane.setAlignment(Pos.CENTER);

        Scene scene = new Scene(myPane, 600, 600);

        stage.setScene(scene);
        stage.setTitle("In-Class9");
        stage.show();
    }
}