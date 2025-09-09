public abstract class AbstractionCon4{
int i;
AbstractionCon4(){
	i= 100;
System.out.println(i);
}
public abstract void get();

public String show(){
System.out.println("Accessing parent class");
return null;
}
}


class A18 extends AbstractionCon4{
A18(int a){
super();
}
public void get(){
System.out.println("A class");
}
 static public void main(String[] args){
A18 ab=new A18(10);

ab.get();
ab.show();


}
}