import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;



public class Main extends Application {


    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        ImageView IV = new ImageView();
        IV.setPreserveRatio(true);
        IV.setFitHeight(400);


        Label label1 = new Label("The consequences of the industrial revolution and\n " +
                "it's consequences have been disastrous for the human race"); // <- Placeholders
        Label label2 = new Label();


        Button button1 = new Button("This does nothing, go ahead and click it");
//        Button button2 = new Button("Yep");
//        Button imageBtn = new Button("This also does nothing");
//        Button imageBtn2 = new Button("Maybe");

        button1.setOnAction(event -> {
            Button buttonA1 = new Button("new placeholder");
        });

        VBox vbox = new VBox(45);
        vbox.getChildren().addAll(button1);

        
        }

//        VBox vbox = new VBox(45, label1, label2, button1, button2, imageBtn, imageBtn2, IV);
//        vbox.setAlignment(Pos.CENTER);


        //Example of an anonymous inner class
//        imageBtn.setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent event) {
//                Image fileImage = new Image("file:Screenshot 2024-11-10 233730.jpg");
//                IV.setImage(fileImage);
//                label2.setText("I lied");
//            }
//        });

        Scene scene = new Scene(vbox, 850, 850);
        stage.setScene(scene);
        stage.setTitle("Bogaloo");
        stage.show();


    }
}
