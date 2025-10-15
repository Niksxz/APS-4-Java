/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAL;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Rafael
 */
public class IniciaDB {
    
    Conexao conexao = new Conexao();

    
     private static final String CREATE =
            // "CREATE TABLE IF NOT EXISTS" -> Comando SQL que cria a tabela apenas se ela ainda não existir.
            // Isso evita erros se a aplicação for iniciada mais de uma vez.
            "CREATE TABLE IF NOT EXISTS medicoes(" +
            "id INT PRIMARY KEY IDENTITY(1,1)," +
            "umidade DECIMAL(10, 2) NOT NULL," +
            "temperatura DECIMAL(10, 2) NOT NULL," +
            "precipitacao DECIMAL (10,2) NOT NULL," +
            "dataHora DATETIME)";

    /**
     * Inicializa o banco de dados executando o comando de criação da tabela.
     * Este método encapsula toda a lógica de conexão e execução do SQL.
     */
    public void init() {
        Connection con = conexao.conectar();
        if (con == null) {
            System.out.println("⚠️ Não foi possível conectar ao banco. Verifique as credenciais ou o driver.");
            return;
        }
        
        try {
             Statement st = con.createStatement();

            // 3. Executa o comando SQL armazenado na constante CREATE.
            // O método execute() é usado para comandos que não retornam um conjunto de resultados (como DDL).
            st.execute(CREATE);

        } catch (SQLException e) {
            // Se ocorrer qualquer erro de SQL durante a conexão ou execução,
            // uma exceção é capturada.
            // Em vez de apenas imprimir o erro, o programa é interrompido lançando uma
            // RuntimeException. Isso acontece porque, se a tabela não puder ser criada,
            // a aplicação não pode funcionar corretamente.
            throw new RuntimeException("Erro ao criar a tabela no DB: " + e.getMessage());
        }
        
        conexao.desconectar();
    }
    
}
