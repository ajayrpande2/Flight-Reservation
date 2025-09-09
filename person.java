class person{
void role()
{
System.out.println("I am a person");
}
}

class father extends person{
void role(){
System.out.println("I am a father");
}

public static void main(String[]a1){
father a=new father();
a.role();
}
}

