import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;


public class Main extends Application {
    public static void main(String[] args) {
        private Circle myCircle = new Circle();

        Button myButton = new Button("Change Color");
        myButton.setOnAction(new ColorHandler());

    }
        private class ColorHandler implements EventHandler<ActionEvent> {
            @Override
            public void handle(ActionEvent e) {
                double red = Math.random();
                double green = Math.random();
                double blue = Math.random();
                myCircle.setFill(new Color(blue, green, red, opacity(1)));
            }
        }
    }
