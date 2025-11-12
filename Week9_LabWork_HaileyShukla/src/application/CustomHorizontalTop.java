/*
 * This top horizontal box contains the image of my favourite book.
 * Author: HaileyShukla
 * COMP228 Lab6 Fall 2025
 */
package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class CustomHorizontalTop extends HBox {
	public CustomHorizontalTop() {
		setAlignment(Pos.CENTER_LEFT);
		setSpacing(12);
		setPadding(new Insets(10));
		setStyle("-fx-border-color: red; -fx-border-width: 1;");

		// favourite book image
		Image img = new Image(getClass().getResource("/application/images/book.jpg").toExternalForm());
		ImageView iv = new ImageView(img);
		iv.setPreserveRatio(true);
		iv.setFitHeight(48); // scale nicely for a header

		// resize the image
		iv.setFitHeight(50);
		iv.setPreserveRatio(true);

		Label title = new Label("Favourite Book: Local Woman Missing");
		getChildren().addAll(iv, title);
	}
}
