/*
 * Main class that shows layout of the application window.
 * Author: HaileyShukla
 * COMP228 Lab6 Fall 2025
 */
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		// create the BorderPane
		BorderPane pane = new BorderPane();

		// top and bottom HBoxes
		pane.setTop(new CustomHorizontalTop()); // HBox with image
		pane.setBottom(new CustomHorizontalBottom()); // HBox with today's date

		// left and right placeholders (red borders)
		pane.setLeft(new CustomPane("Left"));
		pane.setRight(new CustomPane("Right"));

		// center – embedded employment application gridpane
		pane.setCenter(new EmploymentForm());

		// scene and stage
		Scene scene = new Scene(pane, 900, 600);
		primaryStage.setTitle("ShowBorderPane"); // stage title
		primaryStage.setScene(scene); // place the scene in the stage
		primaryStage.show(); // display the stage
	}

	public static void main(String[] args) {
		launch(args);
	}
}
