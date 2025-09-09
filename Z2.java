interface x{
String show(int a);
void show(String a);
}

class Z2 implements x{
public String show(int a){
System.out.println("Hiii");
return null;
}
public void show(String c){
System.out.println("Hello");
}
public static void main(String[]args){
Z2 z=new Z2();
z.show(10);
z.show("eg");
}
}