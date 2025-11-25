/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jcode.sistemaventas_web_app.model.dao;

import com.jcode.sistemaventas_web_app.configuration.DBConexion;
import com.jcode.sistemaventas_web_app.model.dto.Sale;
import com.jcode.sistemaventas_web_app.model.dto.Sale_Detail;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SaleDao {

    // ======================
    // OBTENER ÚLTIMO SERIAL
    // ======================
    public String generateSerial() {
        String serialNumber = null;
        DBConexion connect = new DBConexion();
        String query = "SELECT MAX(serial_Number) AS maxSerial FROM sales";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                serialNumber = rs.getString("maxSerial");
            }

        } catch (SQLException e) {
            System.out.println("Error al generar número de serie: " + e.getMessage());
        }

        return serialNumber;
    }

    // ===========================
    // OBTENER ÚLTIMO ID DE VENTA
    // ===========================
    public int SaleById() {
        int saleId = 0;
        DBConexion connect = new DBConexion();
        String query = "SELECT MAX(id_Sales) AS maxId FROM sales";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                saleId = rs.getInt("maxId");
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener último ID de venta: " + e.getMessage());
        }

        return saleId;
    }

    // ====================================================
    // INSERTAR VENTA Y RETORNAR EL ID GENERADO AUTOMÁTICO
    // ====================================================
    public int addSale(Sale sale) {
        int generatedId = 0;
        DBConexion connect = new DBConexion();
        String query = "INSERT INTO sales (id_Client, id_Employee, serial_Number, sale_Date, total_Price, state) "
                     + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, sale.getClient().getId_Client());
            ps.setInt(2, sale.getEmployee().getId_employee());
            ps.setString(3, sale.getSerial_Number());
            ps.setString(4, sale.getSale_Date());
            ps.setFloat(5, sale.getTotal_Price());
            ps.setString(6, sale.getState());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                }
            }

            System.out.println("Venta registrada correctamente. ID generado: " + generatedId);

        } catch (SQLException e) {
            System.out.println("Error al registrar venta: " + e.getMessage());
        }

        return generatedId;
    }

    // ===========================
    // INSERTAR DETALLE DE VENTA
    // ===========================
    public boolean addSaleDetail(Sale_Detail saleDetail) {
        boolean resultado = false;
        DBConexion connect = new DBConexion();
        String query = "INSERT INTO sale_detail (id_Sales, id_Product, quantity, SubTotal) VALUES (?, ?, ?, ?)";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, saleDetail.getId_Sale());
            ps.setInt(2, saleDetail.getProduct().getId_Product());
            ps.setInt(3, saleDetail.getQuantity());
            ps.setDouble(4, saleDetail.getSubTotal());
            ps.executeUpdate();

            resultado = true;
            System.out.println("Detalle agregado: " + saleDetail.getProduct().getName()
                    + " x" + saleDetail.getQuantity() + " = " + saleDetail.getSubTotal());

        } catch (SQLException e) {
            System.out.println("Error al agregar detalle de venta: " + e.getMessage());
        }

        return resultado;
    }

    // ==========================================
    // MÉTODO OPCIONAL USADO EN EL CONTROLADOR
    // ==========================================
    public int getLastSaleId() {
        int id = 0;
        DBConexion connect = new DBConexion();
        String sql = "SELECT MAX(id_Sales) FROM sales";

        try (Connection con = connect.conexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                id = rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener último ID de venta: " + e.getMessage());
        }

        return id;
    }
}
