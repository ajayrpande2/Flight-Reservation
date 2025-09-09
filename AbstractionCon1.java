public abstract class AbstractionCon1{
public abstract void get();
}

class A15 extends AbstractionCon1{

public void get(){
System.out.println("A class");
}

static public void main(String [] args){
AbstractionCon1 a= new A15();
//A15 a = new A15();
a.get();
}
}