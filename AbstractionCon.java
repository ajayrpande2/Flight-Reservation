public abstract class AbstractionCon{
public abstract void get();
}

class A15 extends AbstractionCon{

public void get(){
System.out.println("A class");
}

static public void main(String [] args){
//AbstractionCon a= new A15();
 A15 a = new A15();
a.get();
}
}