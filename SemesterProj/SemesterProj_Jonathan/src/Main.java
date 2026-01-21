import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.w3c.dom.events.Event;


public class Main extends Application {

    private Scene scene;
    private Image background;
    private Button button1, button2;
    private Label prompt;
    private StackPane pane;
    private VBox vbox;


    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Jonathan's Little Novel");

        pane = new StackPane();
        vbox = new VBox(25);
        vbox.setAlignment(Pos.CENTER);

//        Image file1 = new Image("file:man and dog.png");
//        ImageView background = new ImageView(file1);
//        background.setFitHeight(760);
//        background.setFitWidth(960);
//        background.setPreserveRatio(true);

        Label prompt = new Label("this is like a thing");
        Button button1 = new Button("placeholder action");
        Button button2 = new Button("placeholder action");

        vbox.getChildren().addAll(prompt, button1, button2);
        pane.getChildren().addAll(vbox);


//        //This is where stuff happens and I set it up with a lambda events
//        button1.setOnAction(event -> {
//            Button buttonA1 = new Button("new placeholder");
//            Button buttonA2 = new Button("new placeholder");
//        });
//
//        button2.setOnAction(event -> {
//            Button buttonB1 = new Button("new placeholder");
//            Button buttonB2 = new Button("new placeholder");
//        });
//
//
//
//        VBox gui = new VBox(25);

//        StackPane build = new StackPane();
//        build.getChildren().addAll(gui);
//        StackPane.setAlignment(prompt1, Pos.TOP_CENTER);
//        StackPane.setAlignment(button1, Pos.CENTER);
//        StackPane.setAlignment(button2, Pos.BOTTOM_CENTER);


        Scene scene = new Scene(pane, 960, 760);
        stage.setScene(scene);
        stage.show();
        //Set the image resolutions to 960x760 to downscale <-

        prompt1();
    }

    private void prompt1() {
        prompt.setText("This is a new text");
            button1.setText("This is a new situation");
            button2.setText("This is also different");

            button1.setOnAction(event -> prompt2());

    }

    private void prompt2() {
        prompt.setText("You chose wrong");
        button1.setText("This is a new situation");
        button2.setText("This is also different");

//        button1.setOnAction(event -> Prompt2);

    }
}