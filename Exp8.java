class animal{
    void animal_sound()
    {
        System.out.println("kooooo");
    }
}
class dog extends animal{
    void dog_sound()
    {
        System.out.println("boooo");
    }
}
class Exp8{
    
         public static void main(String args[]){
            dog obj= new dog();

            obj.animal_sound();
            obj.dog_sound();

         }
    }
