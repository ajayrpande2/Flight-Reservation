interface interfaceCon7{
public String save();
public void get();
}

abstract class Demo implements interfaceCon7{
public String save(){
return "abc";
}
}
class Demo1 extends Demo{
public void get(){
System.out.println("Demo 1");
}
}

class Demo2 extends Demo1{
public static void main(String[]args){
Demo1 d=new Demo1();
d.get();
}
}