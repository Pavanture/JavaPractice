package OOPs;

import java.sql.SQLOutput;

class parentClass{
    void display(){
        System.out.println("parentclass methode");
    }

}

class chaildClass extends  parentClass{
     void show(){
         System.out.println("chaild class");
     }
}
public class Inheritance {
    public static void main(String[]args){
        chaildClass obj2 = new chaildClass();
        obj2.display();
        System.out.println();
        obj2.show();
    }
}
