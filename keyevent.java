//20.WRITE A APPLET PROGAMING TO IMPLEMENT KEYBOARD EVENTS

import java.applet.*;
import java.awt.*;
import java.awt.event.*;
public class keyevent extends Applet implements KeyListener
{ 
public void init()
{
addKeyListener(this);
}
public void keyTyped(KeyEvent KB){}
public void keyReleased(KeyEvent KB)
{
showStatus("key on the keyboard is released");
}
public void keyPressed(KeyEvent KB)
{
showStatus("A key on the keyboard is pressed");
}
Font f1=new Font("Courier New",Font.BOLD,20);
public void paint(Graphics GA)
{
GA.setFont(f1);
GA.setColor(Color.blue);
GA.drawString("This applet sense the up/down motion of keys",20,120);
} }
