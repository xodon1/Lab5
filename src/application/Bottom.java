package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import java.time.LocalDate;

public class Bottom extends HBox {
	public Bottom() {
		setPadding(new Insets(10));
		setSpacing(10);
		setAlignment(Pos.CENTER);
		setStyle("-fx-border-color: red; -fx-border-width: 1;");

		Label label = new Label("Date: ");
		Label dateLabel = new Label(LocalDate.now().toString());
		getChildren().addAll(label, dateLabel);
	}
}