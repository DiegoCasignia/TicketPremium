package com.monster.dao;

import com.monster.config.DatabaseConfig;
import com.monster.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UsuarioDAO {

    private static final Logger LOGGER = Logger.getLogger(UsuarioDAO.class.getName());

    private static final String SQL_INSERT =
        "INSERT INTO USUARIO (nombre, email, telefono, username, password, rol) VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
        "UPDATE USUARIO SET nombre = ?, email = ?, telefono = ?, username = ?, password = ?, rol = ? WHERE id_usuario = ?";

    private static final String SQL_DELETE =
        "DELETE FROM USUARIO WHERE id_usuario = ?";

    private static final String SQL_SELECT_ALL =
        "SELECT id_usuario, nombre, email, telefono, username, password, rol FROM USUARIO ORDER BY nombre";

    private static final String SQL_SELECT_BY_ID =
        "SELECT id_usuario, nombre, email, telefono, username, password, rol FROM USUARIO WHERE id_usuario = ?";

    private static final String SQL_SELECT_BY_USERNAME =
        "SELECT id_usuario, nombre, email, telefono, username, password, rol FROM USUARIO WHERE username = ?";

    public List<Usuario> consultarTodos() {
        List<Usuario> lista = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearUsuario(rs));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al consultar usuarios", e);
            throw new RuntimeException("Error al consultar usuarios", e);
        }
        return lista;
    }

    public Usuario buscarPorId(Integer idUsuario) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_BY_ID)) {
            stmt.setInt(1, idUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al buscar usuario por id", e);
            throw new RuntimeException("Error al buscar usuario", e);
        }
        return null;
    }

    public Usuario buscarPorUsername(String username) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_SELECT_BY_USERNAME)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al buscar usuario por username", e);
            throw new RuntimeException("Error al buscar usuario", e);
        }
        return null;
    }

    public Usuario insertar(Usuario usuario) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getTelefono());
            stmt.setString(4, usuario.getUsername());
            stmt.setString(5, usuario.getPassword());
            stmt.setString(6, usuario.getRol());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    usuario.setIdUsuario(rs.getInt(1));
                }
            }
            LOGGER.log(Level.INFO, "Usuario insertado: {0}", usuario.getUsername());
            return usuario;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al insertar usuario", e);
            throw new RuntimeException("Error al insertar usuario", e);
        }
    }

    public boolean actualizar(Usuario usuario) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_UPDATE)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getTelefono());
            stmt.setString(4, usuario.getUsername());
            stmt.setString(5, usuario.getPassword());
            stmt.setString(6, usuario.getRol());
            stmt.setInt(7, usuario.getIdUsuario());
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Usuario actualizado: {0}", usuario.getUsername());
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al actualizar usuario", e);
            throw new RuntimeException("Error al actualizar usuario", e);
        }
    }

    public boolean eliminar(Integer idUsuario) {
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_DELETE)) {
            stmt.setInt(1, idUsuario);
            int filas = stmt.executeUpdate();
            LOGGER.log(Level.INFO, "Usuario eliminado: {0}", idUsuario);
            return filas > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar usuario", e);
            throw new RuntimeException("Error al eliminar usuario", e);
        }
    }

    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        return new Usuario(
            rs.getInt("id_usuario"),
            rs.getString("nombre"),
            rs.getString("email"),
            rs.getString("telefono"),
            rs.getString("username"),
            rs.getString("password"),
            rs.getString("rol")
        );
    }
}
