interface x{
public static int a=10;
String show(int a);
void show(String a);
}

class Z3 implements x{
public String show(int v){
System.out.println("hiii " + a);
return null;
}
public void show(String c){
System.out.println("Hello");
}
public static void main(String[]args){
Z3 z=new Z3();
z.show("cv");
z.show(20);
}
}