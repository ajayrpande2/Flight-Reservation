public final class A2{
final String collegeName="SVCP";
public String show(){
//collegeName="college of Rahul";
System.out.println("calling to A2 class");
System.out.println("global variable value accessing inside the method" +collegeName);
return null;
}
}

class B2{
public static void main(String[]a1){
A2 a=new A2();
a.show();
}
}