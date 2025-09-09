class A8{
static String show(){
System.out.println("parent class");
return null;
}
}

class B8 extends A8{
String show(){
System.out.println("child class");
return null;
}
public static void main(String[]a1){
A8 a=new A8();
a.show();
}
}