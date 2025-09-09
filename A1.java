public final class A1{
public String show(){
System.out.println("calling to A class");
return null;
}
}
class B1{
public static void main(String[]a1){
A1 a=new A1();
a.show();
}
}