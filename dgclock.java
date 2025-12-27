//Exp18.java
//digital clock

import java.applet.*;
import java.awt.*;
import java.util.*;
import java.text.*;
public class dgclock extends Applet implements Runnable{
Thread t=null;
int hours=0,minutes=0,seconds=0;
String timeString="";
public void init() {
setBackground(Color.red);
}
public void start() {
t=new Thread(this);
t.start(); 
}
public void run() {
try {
while(true) {
Calendar cal=Calendar.getInstance();
hours=cal.get(Calendar.HOUR_OF_DAY);
if (hours>12)hours-=12;
minutes=cal.get(Calendar.MINUTE);
seconds=cal.get(Calendar.SECOND);
SimpleDateFormat formatter=new SimpleDateFormat("hh:mm:ss");
Date date=cal.getTime();
timeString=formatter.format(date);
repaint();
t.sleep(1000); //interval given in milliseconds
}
} 
catch(Exception e) {}
}
public void paint(Graphics g) {
Font f=new Font("Arial",Font.BOLD,38);
g.setFont(f);
g.setColor(Color.white);
g.drawString(timeString,50,50);
}
}
