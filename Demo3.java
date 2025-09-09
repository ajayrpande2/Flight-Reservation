class EncapCon{
int age;
String name;
}

class Demo3 extends EncapCon{
public static void main(String[]args){
Demo3 d=new Demo3();
d.age(-1);
System.out.println(d.age);
}
}