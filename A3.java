class A3{
private class Demo{
}
private final String collegeName="COEP";

public String show(){
collegeName="college of Rahul";
System.out.println("Calling to A3 class ");
System.out.println("global variable value accessing inside the method"+collegeName);
return null;
}
public static void main(String[]a1){
A3 a=new A3();
a.show();
}
}

class B3 extends A3 {
public static void main(String[]a1){
B3 b=new B3();
//System.out.println("a.collegeName");
//a.show();
//System.out.println("a.collegeName");
}
}