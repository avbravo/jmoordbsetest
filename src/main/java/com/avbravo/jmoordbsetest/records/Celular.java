/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.avbravo.jmoordbsetest.records;

import com.jmoordb.core.annotation.ViewModel;
import com.jmoordb.core.annotation.builder.CoreBuilder;
import com.jmoordb.core.annotation.builder.CoreViewModelBuilder;

/**
 *
 * @author avbravo
 */
@CoreBuilder
@ViewModel
@CoreViewModelBuilder
public record Celular(Long id, String name) {
    
    
}
