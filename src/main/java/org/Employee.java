package org;

public interface Employee {

    void print();

    default void newPrint(){
        System.out.print("Default method");
    }
}
