//Exp17.java
//combo box program


import java.applet.Applet;
import java.awt.Choice;
import java.awt.Graphics;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.Color; 
import java.util.*; 
public class combox extends Applet implements ItemListener{
 Choice language = null;
  public void init(){
language = new Choice();
  language.add("blue");
 language.add("red");
 language.add("green");
 language.add("black");
add(language);
language.addItemListener(this);
  }
 public void paint(Graphics g){
 String s1;
 String c1=new String("blue");
 String c2=new String("red");
 String c3=new String("green");
 String c4=new String("black");
s1=language.getSelectedItem();
 if (s1.equals(c1))
 setBackground(Color.blue);
 else if(s1.equals(c2))
 setBackground(Color.red);
 else if(s1.equals(c3))
 setBackground(Color.green);
 else
 setBackground(Color.black);
 }
 public void itemStateChanged(ItemEvent arg0) {
 repaint(); 
 }
}