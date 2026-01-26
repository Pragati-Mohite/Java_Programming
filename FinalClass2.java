final class Base
{
        public void Fun() 
        {
            System.out.println("Inside Base Fun");
        }
}
class Derived 
{
    public Base bobj;

    public Derived()
    {
        bobj = new Base();
    }
}

class Finalclass2
{
    public static void main(String A[]) 
    {
        Derived dobj = new Derived();
        dobj.bobj.Fun();
    }
}