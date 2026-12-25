
package com.mycompany.student;
import java.awt.Color;
import javax.swing.*;
class Students extends JFrame{
      JTextField engField,mathField,displayField;
      JLabel engLabel,mathLabel,displayLabel;
      JButton addButton,displayButton,clearButton,multiplyButton,divideButton;
      JTextArea area;
      
      double num1,num2;
      String history="";
      
      Students(){
          setTitle("Student Management System");
          setSize(600,600);
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         
          engField=new JTextField();
          engField.setBounds(250,80,180,30);
          engField.setBorder(BorderFactory.createLineBorder(Color.black,3));
          mathField=new JTextField();
          mathField.setBounds(250,120,180,30);
          mathField.setBorder(BorderFactory.createLineBorder(Color.black, 3));
          engLabel=new JLabel("English Marks: ");
          engLabel.setBounds(60,80,180,30);
          mathLabel=new JLabel("Math Marks: ");
          mathLabel.setBounds(60,120,180,30);
          displayLabel=new JLabel("Display Result: ");
          displayLabel.setBounds(60,200,180,50);
          displayField=new JTextField();
          displayField.setBounds(250,210,180,30);
          displayField.setBorder(BorderFactory.createLineBorder(Color.black,3));
          addButton=new JButton("ADD");
          addButton.setBounds(100,280,80,50);
          displayButton=new JButton("Display");
          displayButton.setBounds(180,280,80,50);
          clearButton=new JButton("Clear");
          clearButton.setBounds(260,280,80,50);
          multiplyButton=new JButton("Multiplication");
          multiplyButton.setBounds(100,340,110,50);
          area=new JTextArea();
          area.setBounds(80,400,400,150);
          area.setBorder(BorderFactory.createLineBorder(Color.BLACK));
          divideButton=new JButton("Divide");
          divideButton.setBounds(220,340,120,50);
          getContentPane().setBackground(Color.LIGHT_GRAY);
 
          
          addButton.addActionListener(e->{
          num1=Double.parseDouble(engField.getText());
          num2=Double.parseDouble(mathField.getText());
          double result=num1+num2;
          history+=num1+" + "+num2+" = "+result+"\n";
          displayField.setText("Result Is: "+result);
          engField.setText("");
          mathField.setText("");
          });
          
          displayButton.addActionListener(e->{
          area.setText(history);
          engField.setText("");
          mathField.setText("");
          displayField.setText("");
          });
          divideButton.addActionListener(e->{
          num1=Double.parseDouble(engField.getText());
          num2=Double.parseDouble(mathField.getText());
          double result=num1/num2;
          history+=num1+" / "+num2+" = "+result+"\n";
          displayField.setText("Result is: "+result);
          engField.setText("");
          mathField.setText("");

          });
          
          clearButton.addActionListener(e->{
          engField.setText("");
          mathField.setText("");
          displayField.setText("");
          });
          multiplyButton.addActionListener(e->{
          num1=Double.parseDouble(engField.getText());
          num2=Double.parseDouble(mathField.getText());
          double result=num1*num2;
          history+=num1+" * "+num2+" = "+result+"\n";

          displayField.setText("Result is: "+result);
          engField.setText("");
          mathField.setText("");
          
          });
          
          
          
          
          
          setLayout(null);
          add(engField);
          add(mathField);
          add(engLabel);
          add(mathLabel);
          add(addButton);
          add(displayButton);
          add(clearButton);
          add(multiplyButton);
          add(displayLabel);
          add(displayField);
          add(area);
          add(divideButton);
          setVisible(true);
      }
      
}

public class Student {

    public static void main(String[] args) {
      new Students();
    }
}
