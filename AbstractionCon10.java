public class AbstractionCon10{
class Inner{
public void show(){
System.out.println("Inner abstract class");
}
}
}

class OuterImpl{
public static void  main(String[]args){
AbstractionCon10 a=new AbstractionCon10();
AbstractionCon10.Inner in=a.new Inner();
in.show();
}
}