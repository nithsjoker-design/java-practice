package java_abstract;

abstract class arithmetic {
    abstract void addm();

    abstract void subm();

    int a = 1;
    int b = 2;
    int c = a + b;
    int d = a - b;
}

class adding extends arithmetic {
    public void addm() {
        System.out.println("adding two values: " + c);
    }

    public void subm() {
        System.out.println("subtracting two values: " + d);
    }
}

class arithmain {
    public static void main(String[] args)
    {
        adding obj = new adding();
        obj.addm();
        obj.subm();
    }
}