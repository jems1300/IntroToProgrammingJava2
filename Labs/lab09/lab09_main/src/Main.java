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
        //img 1
        Image file1 = new Image("file:man and dog.png");
        ImageView myIV = new ImageView(file1);
        myIV.setPreserveRatio(true);
        myIV.setFitHeight(300);

        //img 2
        Image file2 = new Image("file:Window Study.png");
        ImageView myIV2 = new ImageView(file2);
        myIV2.setPreserveRatio(true);
        myIV2.setFitHeight(300);

        //img 3
        Image file3 = new Image("file:Doggy.png");
        ImageView myIV3 = new ImageView(file3);
        myIV3.setPreserveRatio(true);
        myIV3.setFitHeight(300);

        //img 4
        Image file4 = new Image("file:My OC Fixed.png");
        ImageView myIV4 = new ImageView(file4);
        myIV4.setPreserveRatio(true);
        myIV4.setFitHeight(300);

        //img 5
        Image file5 = new Image("file:Swamp Study 1 Finished.png");
        ImageView myIV5 = new ImageView(file5);
        myIV5.setPreserveRatio(true);
        myIV5.setFitHeight(300);

        //img 6
        Image file6 = new Image("file:Study 7 Finished.png");
        ImageView myIV6 = new ImageView(file6);
        myIV6.setPreserveRatio(true);
        myIV6.setFitHeight(300);
        //Similar to our class notes, I wanted to make sure that each image were in the same proportions to relative to
        //each other Height wise


        //I add each image to the Grid, then set the alignment so it's centered on the interface
        GridPane myPane = new GridPane();
        myPane.setAlignment(Pos.CENTER);
        myPane.add(myIV2,1,0);

        myPane.add(myIV,0,0);

        myPane.add(myIV3,2, 0);

        myPane.add(myIV4,0, 1);

        myPane.add(myIV5,1,1);

        myPane.add(myIV6,2,1);

        //myPane.setPadding(new Insets(10, 10, 10, 10));
        //This serves both as my padding and space, so the drawings are not glued to each other
        myPane.setHgap(25);
        myPane.setVgap(25);

        Scene scene = new Scene(myPane, 750, 750);

        stage.setScene(scene);
        stage.setTitle("My Art Gallery!");
        stage.show();
        //Do not forget to add spacing in between the images

    }
}