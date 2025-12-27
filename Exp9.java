//counstracutr overloading program
//class name and multipul function name also same is called as counstructur over loading


class sum


{
    sum(int x,int y)
    {
       
        System.out.println("sum of to integer:"+(x+y));
    }
     sum(int x,int y,int z)
    {
        System.out.println("sum of to integer:"+(x+y+z));

    }
     sum(double x,double y,double z)
    {
       
        System.out.println("sum of to floats:"+(x+y+z));
    }
}
    class Exp9{

    
        public static void main(String args[]){
          sum ob1= new sum (4,5);
          sum  ob2= new sum (4,5,6);
        
         sum ob4= new sum (4.5,5.5,6.5);
        }
        }
  
            