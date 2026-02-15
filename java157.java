import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class java157 extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create a pane to hold the circle
        Pane pane = new Pane();

        // Create a circle
        Circle circle = new Circle(150, 150, 50); // centerX, centerY, radius
        circle.setFill(Color.WHITE); // default color

        // Add the circle to the pane
        pane.getChildren().add(circle);

        // Change color when mouse is pressed
        pane.setOnMousePressed(e -> circle.setFill(Color.BLACK));

        // Change color when mouse is released
        pane.setOnMouseReleased(e -> circle.setFill(Color.WHITE));

        // Create a scene and place it in the stage
        Scene scene = new Scene(pane, 300, 300);
        primaryStage.setTitle("Circle Color Change");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
