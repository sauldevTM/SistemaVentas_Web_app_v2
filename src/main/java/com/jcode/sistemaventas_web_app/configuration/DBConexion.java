package com.jcode.sistemaventas_web_app.configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;
import java.util.logging.Logger;
import java.util.logging.Level;

public class DBConexion {

    private static final Logger LOGGER = Logger.getLogger(DBConexion.class.getName());

    public Connection conexion() {
        Connection connection = null;
        Properties properties = new Properties();

        try {
            InputStream input = getClass().getClassLoader().getResourceAsStream("database.properties");

            if (input == null) {
                LOGGER.warning("Lo siento, no se pudo encontrar el archivo database.properties");
                return null;
            }

            properties.load(input);

            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.user");
            String password = properties.getProperty("db.password");

            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);

            LOGGER.info("Conexión establecida correctamente.");

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error en la conexión", e);
        }

        return connection;
    }
}