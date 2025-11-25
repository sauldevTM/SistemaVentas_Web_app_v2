/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jcode.sistemaventas_web_app.model.dao;

import com.jcode.sistemaventas_web_app.configuration.DBConexion;
import com.jcode.sistemaventas_web_app.interfaces.IClient;
import com.jcode.sistemaventas_web_app.model.dto.Client;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClientDao implements IClient {

    // Método que lista todos los clientes con filtro opcional
    @Override
    public List<Client> listAll(String datos) {
        List<Client> listClient = new ArrayList<>();
        DBConexion connect = new DBConexion();
        String sql = "SELECT * FROM client WHERE dni LIKE ? OR name LIKE ? ORDER BY id_Client DESC";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, "%" + datos + "%");
            ps.setString(2, "%" + datos + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Client client = new Client(
                            rs.getInt("id_Client"),
                            rs.getString("dni"),
                            rs.getString("name"),
                            rs.getString("address"),
                            rs.getString("state")
                    );
                    listClient.add(client);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listClient;
    }

    // Sobrecarga para traer todos los clientes sin filtro
    public List<Client> listAll() {
        return listAll("");
    }

    // Método que lista un cliente por su ID
    @Override
    public Client listById(int id) {
        Client client = null;
        DBConexion connect = new DBConexion();
        String sql = "SELECT * FROM client WHERE id_Client = ?";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    client = new Client(
                        rs.getInt("id_Client"),
                        rs.getString("dni"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("state")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return client;
    }

    // Método para agregar cliente
    @Override
    public boolean add(Client client) {
        boolean resultado = false;
        DBConexion connect = new DBConexion();
        String sql = "INSERT INTO client (dni, name, address, state) VALUES (?, ?, ?, ?)";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, client.getDni());
            ps.setString(2, client.getName());
            ps.setString(3, client.getAddress());
            ps.setString(4, client.getState());
            ps.executeUpdate();
            resultado = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    // Sobrecarga para coincidir con ClientController
    public boolean addClient(Client client) {
        return add(client);
    }

    // Método para actualizar cliente
    @Override
    public boolean update(Client client) {
        boolean resultado = false;
        DBConexion connect = new DBConexion();
        String sql = "UPDATE client SET dni = ?, name = ?, address = ?, state = ? WHERE id_Client = ?";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, client.getDni());
            ps.setString(2, client.getName());
            ps.setString(3, client.getAddress());
            ps.setString(4, client.getState());
            ps.setInt(5, client.getId_Client());
            ps.executeUpdate();
            resultado = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    // Método para eliminar cliente
    @Override
    public boolean delete(int id) {
        boolean resultado = false;
        DBConexion connect = new DBConexion();
        String sql = "DELETE FROM client WHERE id_Client = ?";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            resultado = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    // Método para obtener cliente por DNI
    public Client getByDni(String dni) {
        Client client = null;
        DBConexion connect = new DBConexion();
        String sql = "SELECT * FROM client WHERE dni = ?";

        try (Connection connection = connect.conexion();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    client = new Client(
                        rs.getInt("id_Client"),
                        rs.getString("dni"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("state")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return client;
    }

    // Método para buscar clientes por texto, compatible con ClientController
    public List<Client> searchClient(String texto) {
        return listAll(texto);
    }
}

