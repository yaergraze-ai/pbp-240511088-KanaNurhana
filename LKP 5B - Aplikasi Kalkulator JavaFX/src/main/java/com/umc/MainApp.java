package com.umc;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.math.BigDecimal;

public class MainApp extends Application {
 private TextField display;
 private double operand1=0;
 private String operator="";
 private boolean newNumber=true;
 private boolean error=false;
 @Override public void start(Stage stage){
  display=new TextField("0");display.setEditable(false);display.setAlignment(Pos.CENTER_RIGHT);display.setStyle("-fx-font-size:27px;-fx-background-color:#0b182f;-fx-text-fill:white;-fx-border-color:#304b77;-fx-padding:16;-fx-background-radius:12;");
  GridPane grid=new GridPane();grid.setHgap(10);grid.setVgap(10);
  String[][] rows={{"C","±","÷","×"},{"7","8","9","-"},{"4","5","6","+"},{"1","2","3","="},{"0",".","", ""}};
  for(int r=0;r<rows.length;r++)for(int c=0;c<rows[r].length;c++){
   String text=rows[r][c];if(text.isEmpty())continue;
   Button btn=new Button(text);btn.setPrefSize(73,58);btn.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
   String color=text.equals("=")?"#75b7ff":text.equals("C")?"#f48c9a":"#23395a";
   String foreground=text.equals("=")?"#07162f":"#f5f9ff";
   btn.setStyle("-fx-background-color:"+color+";-fx-text-fill:"+foreground+";-fx-background-radius:10;-fx-font-size:19px;-fx-font-weight:bold;");
   btn.setOnAction(e->press(text));grid.add(btn,c,r);
  }
  VBox root=new VBox(16,display,grid);root.setAlignment(Pos.CENTER);root.setPadding(new Insets(22));root.setStyle("-fx-background-color:#111e35;");
  stage.setTitle("LKP 5B - Kalkulator JavaFX");stage.setScene(new Scene(root,355,440));stage.setResizable(false);stage.show();
 }
 private double current(){return Double.parseDouble(display.getText());}
 private void press(String key){
  if(key.equals("C")){reset();return;}
  if(error){if(key.matches("[0-9]")){reset();}else{return;}}
  switch(key){
   case "±": if(!newNumber||!display.getText().equals("0")){display.setText(format(-current()));}break;
   case "+":case "-":case "×":case "÷":
    if(!operator.isEmpty()&&!newNumber){calculate();if(error)return;}
    operand1=current();operator=key;newNumber=true;break;
   case "=":if(!operator.isEmpty()&&!newNumber)calculate();operator="";newNumber=true;break;
   case ".":if(newNumber){display.setText("0.");newNumber=false;}else if(!display.getText().contains(".")){display.appendText(".");}break;
   default:
    if(key.matches("[0-9]")){if(newNumber){display.setText(key);newNumber=false;}else if(display.getText().length()<16){display.setText(display.getText().equals("0")?key:display.getText()+key);}}break;
  }
 }
 private void calculate(){double b=current();double v;switch(operator){case "+":v=operand1+b;break;case "-":v=operand1-b;break;case "×":v=operand1*b;break;case "÷":if(b==0){fail("Error: div by 0");return;}v=operand1/b;break;default:return;}if(!Double.isFinite(v)){fail("Error: hasil tidak valid");return;}display.setText(format(v));newNumber=true;}
 private static String format(double value){if(value==0)return "0";return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();}
 private void fail(String message){display.setText(message);error=true;newNumber=true;operator="";}
 private void reset(){display.setText("0");operator="";operand1=0;newNumber=true;error=false;}
 public static void main(String[] args){launch(args);}
}
