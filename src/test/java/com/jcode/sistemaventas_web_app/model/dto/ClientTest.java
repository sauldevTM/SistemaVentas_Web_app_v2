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
public class ClientTest {
    
    public ClientTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }

    @Test
    public void testGetId_Client() {
        System.out.println("getId_Client");
        Client instance = new Client();
        int expResult = 0;
        int result = instance.getId_Client();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetId_Client() {
        System.out.println("setId_Client");
        int id_Client = 0;
        Client instance = new Client();
        instance.setId_Client(id_Client);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetDni() {
        System.out.println("getDni");
        Client instance = new Client();
        String expResult = "";
        String result = instance.getDni();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetDni() {
        System.out.println("setDni");
        String dni = "";
        Client instance = new Client();
        instance.setDni(dni);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetName() {
        System.out.println("getName");
        Client instance = new Client();
        String expResult = "";
        String result = instance.getName();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetName() {
        System.out.println("setName");
        String name = "";
        Client instance = new Client();
        instance.setName(name);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetAddress() {
        System.out.println("getAddress");
        Client instance = new Client();
        String expResult = "";
        String result = instance.getAddress();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetAddress() {
        System.out.println("setAddress");
        String address = "";
        Client instance = new Client();
        instance.setAddress(address);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetState() {
        System.out.println("getState");
        Client instance = new Client();
        String expResult = "";
        String result = instance.getState();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetState() {
        System.out.println("setState");
        String state = "";
        Client instance = new Client();
        instance.setState(state);
        //fail("The test case is a prototype.");
    }
    
}
