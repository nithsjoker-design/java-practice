package java_plymorphism;

 class student{
    public void study()
    {
        System.out.println("---student categories---");
    }
}
     class studentTop extends student {
        @Override
    public void study()
    {
        System.out.println("topper");
    }
}
class studentMid extends student
{@Override
    public void study()
    {
        System.out.println("average student");
    }

}
class studentSlow extends student
{@Override
    public void study()
    {
        System.out.println("slow leaner");
    }
}
class neeej
{
    public static void main(String[] args) {
    student s = new student();
    studentTop st = new studentTop();
    studentMid sm = new studentMid();
    studentSlow ss = new studentSlow();
    s.study();
    st.study();
    sm.study();
    ss.study();
    }
}
                                