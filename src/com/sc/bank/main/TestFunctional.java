package com.sc.bank.main;

import com.sc.bank.entity.Car;
import com.sc.bank.entity.Vehicle;
import com.sc.bank.service.ITest;
import com.sc.bank.service.IVehicle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class TestFunctional {



    public static void main(String args[]){

        List<Integer> l = new ArrayList<>();
        l.add(10);
        l.add(8);
        l.add(9);
        l.add(5);
        l.add(4);

        l.stream().reduce(Integer::sum).get();

        l.stream().map(Math::abs).toList().forEach(System.out::println);

        List<String> brands= Arrays.asList("Ford","BMW");

        brands.stream().map(Car::new).forEach(System.out::println);

        System.out.println();

        l.stream().filter(x->x%2==0).map(y->y*2).forEach(System.out::println);

        //System.out.println(list);


        List<Integer> l1=l.stream().map((i)->i*2).collect(Collectors.toList());
        System.out.println(l1);
        System.out.println("before filter");
        System.out.println(l);



        List<Integer> even=  l.stream().filter((i)->i%2==0).collect(Collectors.toList());
        System.out.println(even);
        List<Integer> odd=  l.stream().filter((i)->i%2!=0).collect(Collectors.toList());
        System.out.println(odd);
        System.out.println("after filter");
        System.out.println(l);
//        for(Integer i:l){
//            if(i%2==0)
//                System.out.println("The number is even "+i);
//            else
//                System.out.println("The number is odd "+i);
//        }




        IVehicle car= (Vehicle v)->System.out.println("car is getting started");
        ;
        IVehicle scooter= (Vehicle v)->System.out.println("scooter is getting started");

        ITest addition =(int a,int b )-> a+b;

        ITest substract =(int a,int b )-> a-b;

        ITest multiply =(int a,int b )-> a*b;

        ITest division =(int a,int b )-> a/b;

        System.out.println(addition.compute(10,10));
        System.out.println(substract.compute(10,10));
        System.out.println(multiply.compute(10,10));
        System.out.println(division.compute(10,10));




    }
}
