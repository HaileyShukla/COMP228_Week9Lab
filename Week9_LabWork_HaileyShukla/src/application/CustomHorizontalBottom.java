/*
 * This bottom horizontal box contains the date.
 * Author: HaileyShukla
 * COMP228 Lab6 Fall 2025
 */
package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class CustomHorizontalBottom extends HBox {
	public CustomHorizontalBottom() {
		setAlignment(Pos.CENTER);
		setPadding(new Insets(10));
		setStyle("-fx-border-color: red; -fx-border-width: 1;");

		String today = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, MMM d, yyyy"));
		getChildren().add(new Label("Today: " + today));
	}
}