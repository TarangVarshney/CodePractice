package practice.dsa;

public class Singleton {

    private static final Singleton single_instance = null;

   private Singleton(){
       // prevents creating instance using Reflection
       if(single_instance != null)
           throw new RuntimeException("INstance is already created");

   }

    public static Singleton getSingletonInstance(){
       if(single_instance == null ){
           return new Singleton();
       } else {
           return single_instance;
       }
   }

   //preventions from Serialization and deserialization
    protected Object readResolve() {
        return Singleton.getSingletonInstance();
    }
    //preventiona from obj creation ng cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }

}
