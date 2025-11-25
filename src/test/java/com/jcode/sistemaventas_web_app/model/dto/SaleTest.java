/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.jcode.sistemaventas_web_app.model.dto;

import java.util.List;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Usuario
 */
public class SaleTest {
    
    public SaleTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }

    @Test
    public void testGetId_Sales() {
        System.out.println("getId_Sales");
        Sale instance = new Sale();
        int expResult = 0;
        int result = instance.getId_Sales();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetId_Sales() {
        System.out.println("setId_Sales");
        int id_Sales = 0;
        Sale instance = new Sale();
        instance.setId_Sales(id_Sales);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetClient() {
        System.out.println("getClient");
        Sale instance = new Sale();
        Client expResult = null;
        Client result = instance.getClient();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetClient() {
        System.out.println("setClient");
        Client client = null;
        Sale instance = new Sale();
        instance.setClient(client);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetEmployee() {
        System.out.println("getEmployee");
        Sale instance = new Sale();
        Employee expResult = null;
        Employee result = instance.getEmployee();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetEmployee() {
        System.out.println("setEmployee");
        Employee employee = null;
        Sale instance = new Sale();
        instance.setEmployee(employee);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetSerial_Number() {
        System.out.println("getSerial_Number");
        Sale instance = new Sale();
        String expResult = "";
        String result = instance.getSerial_Number();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetSerial_Number() {
        System.out.println("setSerial_Number");
        String serial_Number = "";
        Sale instance = new Sale();
        instance.setSerial_Number(serial_Number);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetSale_Date() {
        System.out.println("getSale_Date");
        Sale instance = new Sale();
        String expResult = "";
        String result = instance.getSale_Date();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetSale_Date() {
        System.out.println("setSale_Date");
        String sale_Date = "";
        Sale instance = new Sale();
        instance.setSale_Date(sale_Date);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetTotal_Price() {
        System.out.println("getTotal_Price");
        Sale instance = new Sale();
        float expResult = 0.0F;
        float result = instance.getTotal_Price();
        assertEquals(expResult, result, 0);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetTotal_Price() {
        System.out.println("setTotal_Price");
        float total_Price = 0.0F;
        Sale instance = new Sale();
        instance.setTotal_Price(total_Price);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetState() {
        System.out.println("getState");
        Sale instance = new Sale();
        String expResult = "";
        String result = instance.getState();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetState() {
        System.out.println("setState");
        String state = "";
        Sale instance = new Sale();
        instance.setState(state);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetDetails() {
        System.out.println("getDetails");
        Sale instance = new Sale();
        List<Sale_Detail> expResult = null;
        List<Sale_Detail> result = instance.getDetails();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetDetails() {
        System.out.println("setDetails");
        List<Sale_Detail> details = null;
        Sale instance = new Sale();
        instance.setDetails(details);
        //fail("The test case is a prototype.");
    }
    
}
