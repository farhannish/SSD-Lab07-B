//Farhan Nishad Puthiyaveettil - 60306194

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
import java.awt.*;

import static java.lang.Integer.parseInt;

public class CommandUpdate {

    private Stage stage;
    private Command command;

    public CommandUpdate(Stage stage, Command command){
        this.stage = stage;
        this.command = command;
    }

    public void initialieComponents(){
        stage.setTitle("Update Command");

        int commandId = command.getId();

        Label idLabel = new Label("CommandId"+commandId);
        Label commandLabel = new Label("Command Syntax:");
        Label descriptionLabel = new Label("Command Description:");

        TextField commandField = new TextField(command.getCommand());
        TextField descriptionField = new TextField(command.getDescription());

        Button cancelButton = new Button("Cancel");
        Button updateButton = new Button("Update Command");

        cancelButton.setOnAction(e->{
            stage.close();
        });

        updateButton.setOnAction(e->{
                try {
            Connection con = DBUtils.establishConnection();

            String query = "UPDATE commands SET command=?, description=? WHERE id=?";
            PreparedStatement statement = con.prepareStatement(query);

            statement.setString(1, commandField.getText());
            statement.setString(2,descriptionField.getText());
            statement.setInt(3, commandId);

            statement.executeUpdate();
            DBUtils.closeConnection(con, statement);

            stage.close();
        } catch (Exception exception){
                    exception.printStackTrace();
                }
        });

        HBox buttons = new HBox(10);
        buttons.getChildren().addAll(cancelButton, updateButton);

        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.getChildren().addAll(
                idLabel,
                commandLabel,commandField,
                descriptionLabel,descriptionField,
                buttons
        );

        Scene scene = new Scene(vbox, 500,250);

        stage.setScene(scene);
        stage.show();
    }

}
