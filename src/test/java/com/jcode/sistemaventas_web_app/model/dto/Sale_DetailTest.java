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
public class Sale_DetailTest {

    public Sale_DetailTest() {}

    @BeforeClass
    public static void setUpClass() {}

    @AfterClass
    public static void tearDownClass() {}

    @Test
    public void testGetItem() {
        Sale_Detail instance = new Sale_Detail();
        assertEquals(0, instance.getItem());
    }

    @Test
    public void testSetItem() {
        Sale_Detail instance = new Sale_Detail();
        instance.setItem(5);
        assertEquals(5, instance.getItem());
    }

    @Test
    public void testGetId_SaleDetail() {
        Sale_Detail instance = new Sale_Detail();
        assertEquals(0, instance.getId_SaleDetail());
    }

    @Test
    public void testSetId_SaleDetail() {
        Sale_Detail instance = new Sale_Detail();
        instance.setId_SaleDetail(10);
        assertEquals(10, instance.getId_SaleDetail());
    }

    @Test
    public void testGetId_Sale() {
        Sale_Detail instance = new Sale_Detail();
        assertEquals(0, instance.getId_Sale());
    }

    @Test
    public void testSetId_Sale() {
        Sale_Detail instance = new Sale_Detail();
        instance.setId_Sale(8);
        assertEquals(8, instance.getId_Sale());
    }

    @Test
    public void testGetProduct() {
        Sale_Detail instance = new Sale_Detail();
        assertNull(instance.getProduct());
    }

    @Test
    public void testSetProduct() {
        Product product = new Product();
        product.setId_Product(1);
        product.setName("Laptop");

        Sale_Detail instance = new Sale_Detail();
        instance.setProduct(product);

        assertEquals(product, instance.getProduct());
    }

    @Test
    public void testGetQuantity() {
        Sale_Detail instance = new Sale_Detail();
        assertEquals(0, instance.getQuantity());
    }

    @Test
    public void testSetQuantity() {
        Sale_Detail instance = new Sale_Detail();
        instance.setQuantity(3);
        assertEquals(3, instance.getQuantity());
    }

    @Test
    public void testGetSubTotal() {
        Sale_Detail instance = new Sale_Detail();
        assertEquals(0.0F, instance.getSubTotal(), 0.0f);
    }

    @Test
    public void testSetSubTotal() {
        Sale_Detail instance = new Sale_Detail();
        instance.setSubTotal(150.75f);
        assertEquals(150.75f, instance.getSubTotal(), 0.0f);
    }

    @Test
    public void testToString() {
        Product product = new Product();
        product.setName("Teclado");

        Sale_Detail instance = new Sale_Detail(1, 2, 3, product, 4, 50.5f);

        String expected = "Sale_Detail{item=1, id_SaleDetail=2, id_Sale=3, product=Teclado, quantity=4, subTotal=50.5}";
        assertEquals(expected, instance.toString());
    }
}