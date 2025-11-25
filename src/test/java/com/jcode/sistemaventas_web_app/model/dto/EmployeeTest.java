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
public class EmployeeTest {
    
    public EmployeeTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }

    @Test
    public void testGetId_employee() {
        System.out.println("getId_employee");
        Employee instance = new Employee();
        int expResult = 0;
        int result = instance.getId_employee();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetId_employee() {
        System.out.println("setId_employee");
        int id_employee = 0;
        Employee instance = new Employee();
        instance.setId_employee(id_employee);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetDni() {
        System.out.println("getDni");
        Employee instance = new Employee();
        long expResult = 0L;
        long result = instance.getDni();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetDni() {
        System.out.println("setDni");
        long dni = 0L;
        Employee instance = new Employee();
        instance.setDni(dni);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetPassword() {
        System.out.println("getPassword");
        Employee instance = new Employee();
        String expResult = "";
        String result = instance.getPassword();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetPassword() {
        System.out.println("setPassword");
        String password = "";
        Employee instance = new Employee();
        instance.setPassword(password);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetName() {
        System.out.println("getName");
        Employee instance = new Employee();
        String expResult = "";
        String result = instance.getName();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetName() {
        System.out.println("setName");
        String name = "";
        Employee instance = new Employee();
        instance.setName(name);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetPhone() {
        System.out.println("getPhone");
        Employee instance = new Employee();
        String expResult = "";
        String result = instance.getPhone();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetPhone() {
        System.out.println("setPhone");
        String phone = "";
        Employee instance = new Employee();
        instance.setPhone(phone);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetState() {
        System.out.println("getState");
        Employee instance = new Employee();
        String expResult = "";
        String result = instance.getState();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetState() {
        System.out.println("setState");
        String state = "";
        Employee instance = new Employee();
        instance.setState(state);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testGetUser() {
        System.out.println("getUser");
        Employee instance = new Employee();
        String expResult = "";
        String result = instance.getUser();
        assertEquals(expResult, result);
        //fail("The test case is a prototype.");
    }

    @Test
    public void testSetUser() {
        System.out.println("setUser");
        String user = "";
        Employee instance = new Employee();
        instance.setUser(user);
        //fail("The test case is a prototype.");
    }
    
}
