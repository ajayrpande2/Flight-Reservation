interface interfaceCon{

default public void get(){
System.out.println("yes we can write body inside interface using default keyword");
}
default String find(){
System.out.println("yes we can write body inside interface using static keyword from java 1.8");
}

}
class Aj implements interfaceCon{
public static void main(String[]args){
Aj a1=new Aj();
a1.get();
a1.find();
}
}