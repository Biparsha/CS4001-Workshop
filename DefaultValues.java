
public class DefaultValues
{
    boolean b;
    byte by;
    short s;
    char c;
    int a;
    float f;
    double d;
    long l;
    public static void main(String[] args){
        
    DefaultValues obj = new DefaultValues();
    System.out.println("Default boolean :"+ obj.b);
    System.out.println("Default byte :"+ obj.by);
    System.out.println("Default short :"+ obj.s);
    System.out.println("Default char :"+ obj.c +"");
    System.out.println("Default int :"+ obj.a);
    System.out.println("Default float :"+ obj.f);
    System.out.println("Default double :"+ obj.d);
    System.out.println("Default long :"+ obj.l); 
    /*Local varaible inside a methid do NOT get default values.Java resquies local varaibles to be initialized before use.If we try to 
     *print an uninitialized loacal varaible the compiler gives an error but instance variables do get default values automatically.
     * 
    */
    
    
    }
}