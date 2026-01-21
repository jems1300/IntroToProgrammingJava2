import javafx.application.Application;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.List;


public class Main extends Application {
    public static void main(String[] args) {
        List<String> fontFamilies = Font.getFamilies();
        launch();
    }

    public void start(Stage primaryStage) {
        Circle myCircle = new Circle();
        myCircle.setCenterX(100);
        myCircle.setCenterX(100);
        myCircle.setRadius(100);
        myCircle.getStyleClass().add("circle");
        }



        Pane pane = new Pane();

    myCircle.centerXProperty().bind(pane.widthProperty().divide(2));
    myCircle.centerYProperty().bind(pane)


    @Override
    public void start(Stage primaryStage) throws Exception {

    }
}