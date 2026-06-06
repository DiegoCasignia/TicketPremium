package com.monster.config;

/**
 *
 * @author DiegoCasignia
 */

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.DataSource;

public class DatabaseConfig {
    
    private static final Logger LOGGER = Logger.getLogger(DatabaseConfig.class.getName());
    private static HikariDataSource dataSource;
    
    // Configuración de la base de datos
    private static final String DB_URL = "jdbc:mysql://localhost:3306/federacion_futbol_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Pass123.";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    // Configuración del pool
    private static final int MAX_POOL_SIZE = 10;
    private static final int MIN_IDLE = 5;
    private static final int CONNECTION_TIMEOUT = 30000; // 30 segundos
    private static final int IDLE_TIMEOUT = 600000; // 10 minutos
    
    static {
        try {
            // Cargar el driver
            Class.forName(DB_DRIVER);
            
            // Configurar HikariCP
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(DB_URL);
            config.setUsername(DB_USER);
            config.setPassword(DB_PASSWORD);
            config.setDriverClassName(DB_DRIVER);
            config.setMaximumPoolSize(MAX_POOL_SIZE);
            config.setMinimumIdle(MIN_IDLE);
            config.setConnectionTimeout(CONNECTION_TIMEOUT);
            config.setIdleTimeout(IDLE_TIMEOUT);
            
            // Propiedades adicionales
            config.addDataSourceProperty("cachePrepStmts", "true");
            config.addDataSourceProperty("prepStmtCacheSize", "250");
            config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
            config.addDataSourceProperty("useServerPrepStmts", "true");
            config.addDataSourceProperty("useSSL", "false");
            config.addDataSourceProperty("allowPublicKeyRetrieval", "true");
            config.addDataSourceProperty("serverTimezone", "UTC");
            
            dataSource = new HikariDataSource(config);
            LOGGER.info("Pool de conexiones inicializado correctamente");
            
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Error al cargar el driver MySQL", e);
            throw new RuntimeException("No se pudo cargar el driver de MySQL", e);
        }
    }
    
    private DatabaseConfig() {
        // Constructor privado para evitar instanciación
    }
    
    public static Connection getConnection() throws SQLException {
        try {
            return dataSource.getConnection();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al obtener conexión del pool", e);
            throw e;
        }
    }
    
    public static DataSource getDataSource() {
        return dataSource;
    }
    
    public static void closePool() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            LOGGER.info("Pool de conexiones cerrado correctamente");
        }
    }
}