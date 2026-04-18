import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexao {
    public Connection conectar() {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/pacientesmassoterapia", "root", "senha");
            return conn;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar com o Banco de Dados: " + e.getMessage());
            return null;
        }
    }
}