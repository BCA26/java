class student{
    int roll_num;
    void getnum(int n)
{
    roll_num=n;
}
    void putnum()
    {
        System.out.println("roll numbers of the student is:"+roll_num);
    }
}
class test extends  student 
{
    float sub1,sub2;
    void getmarks(float m1,float m2)
    {
        sub1=m1;
        sub2=m2;
    }
    void putmarts()
    {
        System.out.println("marks of the student are ");
          System.out.println("subject1;"+sub1);
         System.out.println("subject2:"+sub2);
    }
}
interface sports
{
    float sports_marks=5.0f;
    void put_sportsmarks();
}
class result extends test implements sports
{
    float tot;
    public void put_sportsmarks()
    {
          System.out.println("student is alloted sports marks:"+sports_marks);
    }
    void display()
    {
        tot=sub1+sub2+sports_marks;
        putnum();
        putmarts();
        put_sportsmarks();
          System.out.println("total marks of the student is;"+tot);
    }
}
class Exp7
{
    public static void main(String args[]){
    result r1=new result();
    r1.getnum(555);
    r1.getmarks(55.5f,78.5f);
    r1.display();
}
}



