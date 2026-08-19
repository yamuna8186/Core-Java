package com.javaintro;

class Island {
    Isolation i;
}

class Isolation {
    Island is;
}

public class GarbageTask {

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Garbage Collected ");
    }

    //out of scope
     void main() {
        System.out.println("out of scope ");
    }

    public static void main(String[] args) {

        //  Nullifying Reference
    	GarbageTask t = new GarbageTask();
    	
        GarbageTask t1 = new GarbageTask();
        System.out.println("t1 : " + t1);

        //  Reassigning Reference
        GarbageTask t2 = new GarbageTask();
        System.out.println("t2 : " + t2);

        GarbageTask t3 = new GarbageTask();
        System.out.println("t3 : " + t3);
        
        t1 = null;
        t2 = t3;

        //  Anonymous Object
        new GarbageTask();

        
        t.main();

        //  Island of Isolation
        Island i1 = new Island();
        Isolation i2 = new Isolation();

        i1.i = i2;
        i2.is = i1;

        i1 = null;
        i2 = null;

        
        System.gc();

    }
}