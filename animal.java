class animal{
void get(){
System.out.println("Lucy is a Dog");
}
}

class dog extends animal{
void get(){
System.out.println("Lucy loves to bark");
}


public static void main(String[]a1){

dog a2=new dog();
a2.get();
}
}