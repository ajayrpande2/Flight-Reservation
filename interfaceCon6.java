interface interfaceCon6{
public String save();
private void show(){
System.out.println("private method");
}
default void get(){
System.out.println("yes we can write body inside interface using default keyword");
}
static void find(){
System.out.println("yes we can write body inside interface using static keyword from java 1.8 onwards");
}
}
class Demo implements interfaceCon6{
public String save(){
return "abc";
}
}
abstract class Demo1 implements interfaceCon6{
}