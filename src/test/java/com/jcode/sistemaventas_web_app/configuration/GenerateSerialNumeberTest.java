/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.jcode.sistemaventas_web_app.configuration;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Usuario
 */
public class GenerateSerialNumeberTest {
    
    public GenerateSerialNumeberTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }

    @Test
    public void testNumberSerial() {
        System.out.println("numberSerial");
        int data = 0;
        GenerateSerialNumeber instance = new GenerateSerialNumeber();
        String expResult = "00000001";
        String result = instance.numberSerial(data);
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }
    
}
