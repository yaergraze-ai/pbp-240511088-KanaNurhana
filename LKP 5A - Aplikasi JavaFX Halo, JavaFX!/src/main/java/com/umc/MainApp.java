package com.umc;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {
 @Override public void start(Stage stage){
  Label eyebrow=new Label("LKP 5A / DESKTOP JAVAFX");eyebrow.setStyle("-fx-text-fill:#81b8f9;-fx-font-size:11px;-fx-font-weight:bold;");
  Label title=new Label("Aplikasi Sapaan");title.setStyle("-fx-text-fill:white;-fx-font-weight:bold;-fx-font-size:28px;");
  Label subtitle=new Label("Masukkan nama untuk melihat sapaan personal.");subtitle.setStyle("-fx-text-fill:#a2b8d9;");
  TextField input=new TextField();input.setPromptText("Contoh: Kana Nurhana");input.setMaxWidth(320);input.setStyle("-fx-background-color:#0b172c;-fx-text-fill:white;-fx-prompt-text-fill:#849bbd;-fx-border-color:#365579;-fx-border-radius:9;-fx-background-radius:9;-fx-padding:12;");
  Button greet=new Button("Sapa sekarang →");greet.setMaxWidth(320);greet.setStyle("-fx-background-color:#8bc0ff;-fx-text-fill:#0b1930;-fx-font-weight:bold;-fx-background-radius:9;-fx-padding:12;");
  Label result=new Label(" ");result.setWrapText(true);result.setStyle("-fx-text-fill:#bfe6ff;-fx-font-size:15px;");
  greet.setOnAction(e->{String n=input.getText().trim();if(n.isEmpty()){result.setText("Nama tidak boleh kosong!");result.setStyle("-fx-text-fill:#ff9aa8;-fx-font-size:15px;");}else{result.setText("Halo, "+n+"! Selamat datang di JavaFX.");result.setStyle("-fx-text-fill:#bfe6ff;-fx-font-size:15px;");}});
  input.setOnAction(e->greet.fire());
  VBox root=new VBox(14,eyebrow,title,subtitle,input,greet,result);root.setAlignment(Pos.CENTER);root.setPadding(new Insets(40));root.setStyle("-fx-background-color:linear-gradient(to bottom,#142646,#0b1429);");
  stage.setTitle("LKP 5A - Sapaan JavaFX");stage.setScene(new Scene(root,500,390));stage.setMinWidth(420);stage.show();
 }
 public static void main(String[] args){launch(args);}
}
