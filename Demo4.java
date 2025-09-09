class EncapCon1{
int age = 30;
String name;
String aadharCard = "24517894561424";
}

class Demo4 extends EncapCon1{
public static void main(String[]args){

Demo4 d=new Demo4();
d.age = -1;
d.aadharCard = "51479764521852";
System.out.println(d.age);
System.out.println(d.aadharCard);
}
}