class A5 {
private String show(){
System.out.println("Parent class");
return null;
}
}

class B5 extends A5 {
private String show(){
System.out.println("child class");
return null;
}

public static void main(String[]a1)
{
B5 a=new B5();
a.show();
//a.show();
}
}