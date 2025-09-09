class A7{
private String show(){
System.out.println("parent class");
return null;
}
}

class B7 extends A7{
private String show(){
System.out.println("child class");
return null;
}

public static void main(String[]a1){
A7 a=new A7();
a.show();
}
}