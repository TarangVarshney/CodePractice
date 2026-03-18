package practice.tree;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Test1 {

    int count=10;
}

//Method method = TestAnnotation.class.getMethod("myMethod");
//
//        if (method.isAnnotationPresent(MyCustomAnnotation.class)) {
//MyCustomAnnotation annotation = method.getAnnotation(MyCustomAnnotation.class);
//            System.out.println("Value: " + annotation.value());
//        System.out.println("Count: " + annotation.count());
//        }
