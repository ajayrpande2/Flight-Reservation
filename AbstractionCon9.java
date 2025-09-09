public abstract class AbstractionCon9{
class Inner{
public void show(){
System.out.println("Inner abstract class");
}
}
}

class OuterImpl extends AbstractionCon9{
public static void main(String[] args){
OuterImpl a=new OuterImpl();
AbstractionCon9.Inner in=a.new Inner();
in.show();
}
}