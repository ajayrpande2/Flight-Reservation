class A10{
 String show(){
System.out.println("parent class");
return null;
}
}

class B10 extends A10{
 String show(){
System.out.println("child class");
return null;
}
public static void main(String[]a1){
A10 a=new A10();
a.show();
B10 a2=new B10();
a2.show();
A10 a3=new B10();
a3.show();
}
}