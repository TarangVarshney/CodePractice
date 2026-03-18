package practice.factory;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Singleton implements Cloneable, Serializable {
    private static Singleton instance;
    private Singleton(){
        if(instance != null){
            throw new RuntimeException("Use getInstance method");
        }
    }
    static Singleton getInstance(){
        if(instance == null){
            instance =  new Singleton();
        }
        return instance;
    }

    protected Object readResolve(){
        return instance;
    }

    @Override
    public Singleton clone() {
        throw new RuntimeException();
    }

    public static void main(String[] args) throws InvocationTargetException, InstantiationException, IllegalAccessException, CloneNotSupportedException, IOException, ClassNotFoundException {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("singleton.obj"));
        out.writeObject(s1);
        out.close();

        ObjectInputStream in = new ObjectInputStream(new FileInputStream("singleton.obj"));
        Singleton s5 = (Singleton) in.readObject();
        in.close();
        System.out.print(s1 == s5);

        Singleton s4 = (Singleton) s1.clone();
        System.out.print(s1 == s4);

        Constructor<?>[] c = Singleton.class.getDeclaredConstructors();
        c[0].setAccessible(true);
        Singleton s3 = (Singleton) c[0].newInstance();

        System.out.print(s1 == s3);
        System.out.print(s1.equals(s3));

    }
}
