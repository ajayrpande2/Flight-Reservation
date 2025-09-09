import java.io.*;
class A13{
String show(){
System.out.println("parent class");
return null;
}
}

class B13 extends A13{
String show() throws ArrayIndexOutOfBoundsException{
System.out.println("child class");
return null;
}
public static void main(String[]a1){

}
}