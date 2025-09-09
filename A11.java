//Exception Handling

import java.io.IOException;
class A11{
String show() throws IOException{
System.out.println("parent class");
return null;
}
}

class B11 extends A11{
String show(){
System.out.println("child class");
return null;
}

public static void main(String[]a1){
A11 a=new A11();
a.show();
B11 a2=new B11();
a2.show();
A11 a3=new B11();
a3.show();
}
}