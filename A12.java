import java.io.*;
class A12{

String show() throws IOException{
System.out.println("parent class");
return null;
}
}

class B12 extends A12{
String show() throws FileNotFoundException{
System.out.println("child class");
return null;
}
public static void main(String[]a1) throws IOException{
A12 a=new A12();
a.show();
}
}