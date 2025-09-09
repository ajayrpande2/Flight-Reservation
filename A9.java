class A10{
static String show(){
System.out.println("parent class");
return null;
}
}

class B10 extends A10{
static String show(){
System.out.println("child class");
return null;
}
public static void main(String[]a1){
A10 a=new A10();
a.show();
}
}