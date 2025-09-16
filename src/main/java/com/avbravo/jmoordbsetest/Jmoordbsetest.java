/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.avbravo.jmoordbsetest;

import com.avbravo.jmoordbsetest.clases.Car;
import com.avbravo.jmoordbsetest.clases.CarBuilder;
import com.avbravo.jmoordbsetest.clases.Deporte;
import com.avbravo.jmoordbsetest.clases.DeporteBuilder;
import com.avbravo.jmoordbsetest.clases.People;
import com.avbravo.jmoordbsetest.clases.PeopleBuilder;
import com.avbravo.jmoordbsetest.records.Celular;
import com.avbravo.jmoordbsetest.records.CelularBuilder;
import com.avbravo.jmoordbsetest.records.CelularViewModel;

/**
 *
 * @author avbravo
 */
public class Jmoordbsetest {

    public static void main(String[] args) {
        System.out.println("Hello World!");

        Car car = new CarBuilder()
                .withName("Toyota")
                .build();

        People p = new PeopleBuilder()
                .withId(3L)
                .withName("Aristides")
                .build();

        Deporte d = new DeporteBuilder()
                .setIddeporte(6L)
                .build();

        // Builder
        Celular celular = new CelularBuilder()
                .id(7L)
                .name("Aristides")
                .build();

        /**
         * ViewModel
         */
        CelularViewModel cel1 = new CelularViewModel();
        cel1.setId(4L);
        cel1.setName("Ana");

        //ViewModel to Record de los datos creados 
        Celular c = cel1.toRecord();
        System.out.println("ViewModel a Record" + c.toString());

        //ViewModel to Record pasando el Viewmodel
        Celular c2 = cel1.toRecord(new CelularViewModel(8L, "Dianna"));
        System.out.println("ViewModel to Record how parameter " + c2.toString());

        // Record a ViewModel
        // Convierte un record a ViewModel
        CelularViewModel cvm = cel1.toViewModel(new Celular(2L, "Maria"));

        System.out.println("Record to ViewModel " + cvm.toString());
        //  fALTA UN BUILDER APLICADO A ViewModel generado
        //       View Model debe llevar validaciones

    }
}
