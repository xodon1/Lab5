package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import java.util.Objects;

public class Top extends HBox {
	public Top() {
		setPadding(new Insets(10));
		setSpacing(10);
		setAlignment(Pos.CENTER);
		setStyle("-fx-border-color: red; -fx-border-width: 1;");

		ImageView img = new ImageView(
			new Image(Objects.requireNonNull(
				getClass().getResource("/application/champs.jpg")
				).toExternalForm())
);
			img.setPreserveRatio(true);
			img.setFitHeight(120);
			
			getChildren().add(img);
		}
}