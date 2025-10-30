package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class EmploymentApp extends VBox {
	public EmploymentApp() {
		setPadding(new Insets(10, 20, 20, 20));
		setSpacing(12);
		setAlignment(Pos.TOP_CENTER);

		Label title = new Label("Employment Application");
		title.setFont(Font.font("System", FontWeight.BOLD, 22));
		title.setStyle("-fx-text-fill: black;" + "-fx-border-color: transparent transparent red transparent;"
				+ "-fx-border-width: 0 0 3 0;");

		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(8);
		grid.setPadding(new Insets(10, 0, 0, 0));
		grid.setAlignment(Pos.TOP_CENTER);

		ColumnConstraints c0 = new ColumnConstraints();
		c0.setPrefWidth(170);
		ColumnConstraints c1 = new ColumnConstraints();
		c1.setPrefWidth(520);
		grid.getColumnConstraints().addAll(c0, c1);
		grid.setMaxWidth(c0.getPrefWidth() + c1.getPrefWidth());

		TextField tfFirst = new TextField();
		TextField tfLast = new TextField();
		TextField tfEmail = new TextField();
		TextField tfPortfolio = new TextField("http://");
		TextField tfPosition = new TextField();
		TextField tfSalary = new TextField();
		DatePicker dpStart = new DatePicker();
		TextField tfPhone = new TextField();
		TextField tfFax = new TextField();
		ToggleGroup relocateGroup = new ToggleGroup();
		RadioButton rbYes = new RadioButton("Yes");
		rbYes.setToggleGroup(relocateGroup);
		RadioButton rbNo = new RadioButton("No");
		rbNo.setToggleGroup(relocateGroup);
		RadioButton rbUnsure = new RadioButton("Not sure");
		rbUnsure.setToggleGroup(relocateGroup);
		TextField tfLastCompany = new TextField();
		TextArea taRef = new TextArea();
		taRef.setPrefRowCount(5);

		Button btnSend = new Button("Send Application");
		btnSend.setOnAction(e -> System.out.println("Application Sent"));

		int r = 0;
		grid.add(new Label("First name *"), 0, r);
		grid.add(tfFirst, 1, r++);
		grid.add(new Label("Last name *"), 0, r);
		grid.add(tfLast, 1, r++);
		grid.add(new Label("Email *"), 0, r);
		grid.add(tfEmail, 1, r++);
		grid.add(new Label("Portfolio website"), 0, r);
		grid.add(tfPortfolio, 1, r++);
		grid.add(new Label("Position you are applying for"), 0, r);
		grid.add(tfPosition, 1, r++);
		grid.add(new Label("Salary requirements"), 0, r);
		grid.add(tfSalary, 1, r++);
		grid.add(new Label("When can you start?"), 0, r);
		grid.add(dpStart, 1, r++);
		grid.add(new Label("Phone *"), 0, r);
		grid.add(tfPhone, 1, r++);
		grid.add(new Label("Fax"), 0, r);
		grid.add(tfFax, 1, r++);

		HBox relocateBox = new HBox(12, rbYes, rbNo, rbUnsure);
		grid.add(new Label("Are you willing to relocate?"), 0, r);
		grid.add(relocateBox, 1, r++);

		grid.add(new Label("Last company worked for"), 0, r);
		grid.add(tfLastCompany, 1, r++);
		grid.add(new Label("References / Comments / Questions"), 0, r);
		grid.add(taRef, 1, r++);

		grid.add(btnSend, 1, r);

		getChildren().setAll(title, grid);
	}
}