package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class SidePane extends StackPane {
	public SidePane(String title) {
		setPadding(new Insets(10));
		setStyle("-fx-border-color: red; -fx-border-width: 1;");
		setPrefWidth(80); // keeps left/right narrow like the slide
		Label l = new Label(title);
		StackPane.setAlignment(l, Pos.CENTER);
		getChildren().add(l);
	}
}