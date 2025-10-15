/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Rafael
 */
public class DadosDAO {

    public String mensagem;

    Conexao conexao = new Conexao();

    public void salvarDados(List<String> listaDados) {

        this.mensagem = "";

        Connection con = conexao.conectar();

        if (con == null) {
            System.out.println("⚠️ Não foi possível conectar ao banco. Verifique as credenciais ou o driver.");
            System.out.println(conexao.mensagem);
            return;
        }
        try {
            String instrucaoSql = "insert into medicoes "
                    + "(umidade, temperatura, precipitacao, dataHora) "
                    + "values"
                    + "(?,?,?,?)";
                  

            // 3. Preparar a instrução SQL
            PreparedStatement stmt = con.prepareStatement(instrucaoSql);

            // 4. Substituir os '?' pelos valores reais, que estão no objeto pessoa.
            stmt.setString(1, listaDados.get(0));   // O 1º '?' será a umidade
            stmt.setString(2, listaDados.get(1));  // O 2º '?' será a temperatura
            stmt.setString(3, listaDados.get(2)); // O 3º '?' será a precipitacao
            stmt.setString(4, listaDados.get(3)); // O 4º '?' será a DATA E HORA

            // 5. Executar o comando no banco de dados
            stmt.execute();

            // 6. Desconectar do banco de dados
            conexao.desconectar();

            // 7. Definir a mensagem de sucesso
            this.mensagem = "Dados cadastrados com sucesso!";
        } catch (SQLException e) {
            // Se ocorrer um erro de SQL (ex: tabela não existe, campo com tipo errado), 
            // a exceção é capturada e a mensagem de erro é definida.
            this.mensagem = "Erro de comunicação com o Banco de Dados.";
        }
    }

}
