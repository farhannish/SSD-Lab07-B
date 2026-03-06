// Syed Zubair - 60304661

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CommandAddition {

    private Stage stage;

    public CommandAddition(Stage primaryStage) {
        this.stage = primaryStage;
    }

    public void initializeComponents() {

        stage.setTitle("Add New Command");

        Label idLabel = new Label("Command ID");
        Label syntaxLabel = new Label("Command Syntax");
        Label descLabel = new Label("Command Description");

        TextField idField = new TextField();
        TextField syntaxField = new TextField();
        TextField descField = new TextField();

        Button cancelBtn = new Button("Cancel");
        Button addBtn = new Button("Add Command");

        // Created an cancel button
        cancelBtn.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {
                stage.close();
            }
        });

        // Created an added button
        addBtn.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent event) {

                try {

                    Connection con = DBUtils.establishConnection();

                    String query = "INSERT INTO commands (id, command, description) VALUES (?, ?, ?)";

                    PreparedStatement stmt = con.prepareStatement(query);

                    stmt.setInt(1, Integer.parseInt(idField.getText()));
                    stmt.setString(2, syntaxField.getText());
                    stmt.setString(3, descField.getText());

                    stmt.executeUpdate();

                    DBUtils.closeConnection(con, stmt);

                    stage.close();

                } catch (SQLException e) {
                    System.out.println("Error inserting data: " + e.getMessage());
                }

            }
        });

        HBox buttonBox = new HBox();
        buttonBox.setSpacing(10);
        buttonBox.getChildren().addAll(cancelBtn, addBtn);

        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.getChildren().addAll(
                idLabel, idField,
                syntaxLabel, syntaxField,
                descLabel, descField,
                buttonBox
        );

        Scene scene = new Scene(vbox, 500, 250);

        stage.setScene(scene);
        stage.show();

    }

}



