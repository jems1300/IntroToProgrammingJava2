import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Main extends Application {
    private double radians = 0.0;
    private Circle ball = new Circle();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        ball.setCenterX(250);
        ball.setCenterY(25);
        ball.setRadius(25);
        ball.setFill(Color.BLACK);

        Pane root = new Pane();
        root.getChildren().add(ball);

        Scene scene = new Scene(root, 500, 500);

        AnimationTimer timer = new MyTimer();
        timer.start();

        primaryStage.setScene(scene);
        primaryStage.setTitle("Dropped Ball Demo");
        primaryStage.show();
    }

    private class MyTimer extends AnimationTimer {
        public void handle(long now) {
            double height = ball.getCenterY();
            height += 1;

            if (height <= 475) {
                ball.setCenterY(height);
                ball.setCenterX(5);
            }
        }
    }
}
