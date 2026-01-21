import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application{
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        Image imageFromFile = new Image("file:Illustration.png");
        Image imageFromWeb = new Image("https://soundcloud.com/1st_random_guy/sets/stuff");
        ImageView fileIV = new ImageView(imageFromFile);
        ImageView webIV = new ImageView(imageFromWeb);

        fileIV.setPreserveRatio(true);
        fileIV.setFitHeight(300);
        webIV.setPreserveRatio(true);
        fileIV.setFitWidth(300);

        VBox vbox = new VBox(25, fileIV, webIV);
        vbox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vbox, 750, 750);

        stage.setScene(scene);
        stage.setTitle("Image Demo");
        stage.show();
    }
}