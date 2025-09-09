interface interfaceCon8{
public String save();
public void get();
}

interface I extends interfaceCon8{
public void delete();
}

class Demo implements I{
public void delete(){
}

public String show(){


System.out.println("Addition is: ", add);
}
public String save(){
System.out.println("Accessing interface using extend keyword");
return null;
}
public void get(){
}
}
class Demo1 extends Demo{
public static void main(String []args){
Demo d=new Demo();
d.save();
}
}
