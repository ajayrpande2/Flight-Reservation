class A4{
private class Demo{
}
private String collegeName="COEP";
private String show(){
collegeName="college of Rahul";
System.out.println("calling to A class");
System.out.println("global variable value accessing inside the method"+collegeName);
return null;
}
public static void main(String[]a1){
A4 a=new A4();
a.show();
}
}

class B4 extends A4{
public static void main(String[]a1){
A4 a=new A4();
//System.out.println("a.collegeName");
a.show();
//System.out.println("a.collegeName");
}
}