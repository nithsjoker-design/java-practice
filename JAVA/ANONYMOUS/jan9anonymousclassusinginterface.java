package ANONYMOUS;

class hivve {
     void Hacker(){
        System.out.println("openly created method !!");
     }
}
class mainanonymous
{
    public static void main(String[]args)
    {
        hivve obj = new hivve() {
        public void Hacker()
        {
            System.out.println("anonymously created method!!!");
        }
    };
    obj.Hacker();
    }
}