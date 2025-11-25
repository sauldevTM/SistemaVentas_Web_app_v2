/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jcode.sistemaventas_web_app.model.dto;

import java.io.Serializable;

public class Sale_Detail implements Serializable {

    private int item;
    private int id_SaleDetail;
    private int id_Sale;
    private Product product;
    private int quantity;
    private float subTotal;

    public Sale_Detail() {}

    public Sale_Detail(int item, int id_SaleDetail, int id_Sale, Product product, int quantity, float subTotal) {
        this.item = item;
        this.id_SaleDetail = id_SaleDetail;
        this.id_Sale = id_Sale;
        this.product = product;
        this.quantity = quantity;
        this.subTotal = subTotal;
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public int getId_SaleDetail() {
        return id_SaleDetail;
    }

    public void setId_SaleDetail(int id_SaleDetail) {
        this.id_SaleDetail = id_SaleDetail;
    }

    public int getId_Sale() {
        return id_Sale;
    }

    public void setId_Sale(int id_Sale) {
        this.id_Sale = id_Sale;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public float getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(float subTotal) {
        this.subTotal = subTotal;
    }

    @Override
    public String toString() {
        return "Sale_Detail{" +
                "item=" + item +
                ", id_SaleDetail=" + id_SaleDetail +
                ", id_Sale=" + id_Sale +
                ", product=" + (product != null ? product.getName() : "null") +
                ", quantity=" + quantity +
                ", subTotal=" + subTotal +
                '}';
    }
}



