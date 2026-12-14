
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */
public class conectaDAO {
    
    public Connection connectDB() {
        Connection conn = null;

        try {
            
            String url = "jdbc:mysql://localhost:3306/atividade1?useSSL=false&serverTimezone=UTC";
            String usuario = System.getenv().getOrDefault("DB_USER", "root");
            String senha = System.getenv().getOrDefault("DB_PASSWORD", ""); 
            
            conn = DriverManager.getConnection(url, usuario, senha);

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ConectaDAO: " + erro.getMessage());
        }
        return conn;
    }
    
}
