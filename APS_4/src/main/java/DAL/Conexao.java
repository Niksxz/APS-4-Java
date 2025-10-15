/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Esta classe é responsável por gerenciar a conexão com o banco de dados. Ela
 * tem dois métodos principais: um para abrir a conexão (conectar) e outro para
 * fechá-la (desconectar). Centralizar a lógica de conexão aqui simplifica o
 * restante do código, especialmente a classe DAO.
 */
public class Conexao {

    // O objeto Connection é a representação da conexão com o banco de dados em si.
    private static Connection conexao;

    // Uma mensagem para reportar erros que possam ocorrer durante a conexão ou desconexão.
    public String mensagem;
    String url = "jdbc:sqlserver://localhost:1433;databaseName=APS_4;encrypt=false;";
    String user = "sa";
    String password = "123456";

    /**
     * Tenta estabelecer uma conexão com o banco de dados SQL Server.
     *
     * @return um objeto Connection se a conexão for bem-sucedida, ou null se
     * falhar.
     */
    public Connection conectar() {
        this.mensagem = "";
        try {
            if (conexao == null || conexao.isClosed()) {
                conexao = DriverManager.getConnection(url, user, password);
            }
        } catch (SQLException e) {
            // Se qualquer coisa der errado durante a tentativa de conexão (servidor offline, 
            // usuário/senha errados, banco de dados não existe), uma SQLException é lançada.
            this.mensagem = "Erro de conexão com o Banco de Dados: " + e.getMessage();
        }
        // Retorna o objeto de conexão. Se houve erro, será null.
        return conexao;
    }

    /**
     * Fecha a conexão com o banco de dados, se ela estiver aberta. É muito
     * importante sempre fechar a conexão após o uso para liberar recursos do
     * banco.
     */
    public void desconectar() {
        try {
            // Verifica se a conexão não está nula e se está aberta antes de tentar fechar.
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
            }
        } catch (SQLException e) {
            // Captura um possível erro ao tentar fechar a conexão.
            this.mensagem = "Erro ao fechar a conexão com o Banco de Dados: " + e.getMessage();
        }
    }

}
