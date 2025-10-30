package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.geometry.Insets;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		BorderPane pane = new BorderPane();

		Top top = new Top();
		Bottom bottom = new Bottom();
		SidePane left = new SidePane("Left");
		SidePane right = new SidePane("Right");
		EmploymentApp center = new EmploymentApp();
		
		pane.setTop(top);
		pane.setBottom(bottom);
		pane.setLeft(left);
		pane.setRight(right);
		pane.setCenter(center);
		
		BorderPane.setMargin(top, new Insets(8,8,8,8));
		BorderPane.setMargin(bottom, new Insets(8,8,8,8));
		BorderPane.setMargin(left, new Insets(8,4,8,8));
		BorderPane.setMargin(right, new Insets(8,8,8,4));
		BorderPane.setMargin(center, new Insets(4,8,4,8));
		
		Scene scene = new Scene(pane, 1000, 750);
		primaryStage.setTitle("FXLab5- Employment Application");
		primaryStage.setScene(scene);
		primaryStage.show();
}

	public static void main(String[] args) { launch(args); }
}