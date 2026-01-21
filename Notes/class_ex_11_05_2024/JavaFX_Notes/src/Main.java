import javafx.application.Application;
import javafx.scene.Scene;

import javafx.stage.Stage;

public class Main {
    public static void main(String[] args) {


        public void start(Stage primaryStage) {
            Circle myCircle = new Circle();
            myCircle.setCenterX(100);
            myCircle.setCenterY(100);
            myCircle.setRadius(100);
            myCircle.getStyleClass().add("circle");

            Pane pane = new Pane();
            pane.getChildren().add(myCircle);

            Scene scene = new Scene(pane, 200, 200);
            scene.getStylesheets().add(this.getClass()).getResource("style.css")

            }

        }
    }
}