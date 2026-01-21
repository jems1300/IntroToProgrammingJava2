import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Label;

public class Main extends Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        Label label1 = new Label("This is the first label.");
        Label label2 = new Label("This is the second label.");
        Label label3 = new Label("This is the third label.");

        HBox hbox = new HBox(10, label1, label2, label3);
        hbox.setPadding(new Insets(10,0,0,10));
        hbox.setAlignment(Pos.CENTER);

        Label label4 = new Label("This is the fourth label.");
        Label label5 = new Label("This is the fifth label");

        VBox vbox = new VBox(10, hbox, label4, label5);
        vbox.setPadding(new Insets(10, 0, 0, 10));

        Label label6 = new Label("This is the sixth label");

        FlowPane flowPane = new FlowPane();
        flowPane.getChildren().add(vbox);
        flowPane.getChildren().add(label6);
        flowPane.setOrientation(Orientation.VERTICAL);

        Scene scene = new Scene(flowPane, 500, 200);

        stage.setScene(scene);
        stage.setTitle("Layout Demo");
        stage.show();
    }
}