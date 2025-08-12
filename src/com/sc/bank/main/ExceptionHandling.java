package com.sc.bank.main;

import com.sc.bank.entity.DebitAccount;
import com.sc.bank.exceptions.TestException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

public class ExceptionHandling {

    public static void main(String args[])  {

        Map<Integer, String> m = new TreeMap<>();
        m.put(101,"This");
        System.out.println(m.put(106,"is"));
        System.out.println(m.put(106,"was"));
        m.put(100,"Map");
        m.put(99,"example");

        System.out.println(m);


        Set<String> al = new TreeSet<>();
        al.add("world");
        System.out.println(al.add("hello"));
        System.out.println(al.add("Hello"));
        System.out.println(al.add("hello"));


        System.out.println(al);


//        try {
//                fileReading("C:\\Users\\kavita\\scb\\demo\\SCB\\out\\production\\SCB\\test.txt");
//        } catch (FileNotFoundException e) {
//            System.out.println(e);
//        } catch (SQLException e) {
//            System.out.println(e);
//        } catch (TestException e) {
//            System.out.println(e);
//    }
//        System.out.println("end of the program");
    }

    public static void fileReading(String fileName) throws FileNotFoundException, SQLException, TestException {
            if(true){
                throw new TestException("my wish");
            }
       FileReader fr = new FileReader(fileName);
    }
}
