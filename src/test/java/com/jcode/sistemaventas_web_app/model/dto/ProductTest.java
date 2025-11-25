/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.jcode.sistemaventas_web_app.model.dto;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Usuario
 */
public class ProductTest {
    
    public ProductTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }

    @Test
    public void testGetId_Product() {
        System.out.println("getId_Product");
        Product instance = new Product();
        int expResult = 0;
        int result = instance.getId_Product();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetId_Product() {
        System.out.println("setId_Product");
        int id_Product = 0;
        Product instance = new Product();
        instance.setId_Product(id_Product);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetName() {
        System.out.println("getName");
        Product instance = new Product();
        String expResult = "";
        String result = instance.getName();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetName() {
        System.out.println("setName");
        String name = "";
        Product instance = new Product();
        instance.setName(name);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetPrice() {
        System.out.println("getPrice");
        Product instance = new Product();
        float expResult = 0.0F;
        float result = instance.getPrice();
        assertEquals(expResult, result, 0);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetPrice() {
        System.out.println("setPrice");
        float price = 0.0F;
        Product instance = new Product();
        instance.setPrice(price);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetStock() {
        System.out.println("getStock");
        Product instance = new Product();
        int expResult = 0;
        int result = instance.getStock();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetStock() {
        System.out.println("setStock");
        int stock = 0;
        Product instance = new Product();
        instance.setStock(stock);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetState() {
        System.out.println("getState");
        Product instance = new Product();
        String expResult = "";
        String result = instance.getState();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetState() {
        System.out.println("setState");
        String state = "";
        Product instance = new Product();
        instance.setState(state);
        //fail("The test case is a prototype.");
    }
    
}
