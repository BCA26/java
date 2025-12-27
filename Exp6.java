public class Exp6
{
    void area(double r)
    {
        double a;
        a=3.142*r*r;
        System.out.println("area of circle is:="+a);
    }
    void area(double l,double b)
    {
        double a;
        a=l*b;
        System.out.println("area of rectangle:="+a);
    }
    public static void main(String args[]){
        Exp6 obj=new Exp6();
        obj.area(10.5);
        obj.area(5.5,8.5);
    }
}