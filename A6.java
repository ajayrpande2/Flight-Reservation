class A6{
String show(){
System.out.println("parent class");
return null;
}
}

class B6 extends A6{
protected String show(){
System.out.println("child class");
return null;
}

public static void main(String[]a1){
B6 a=new B6();
a.show();
}
}