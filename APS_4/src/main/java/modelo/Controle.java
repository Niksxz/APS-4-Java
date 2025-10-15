/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import DAL.DadosDAO;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Rafael
 */
public class Controle {
    
    public String mensagem;
    
    
    public void cadastrarDados(List<String> listaDados){    
         /*Captura a data e hora atual, formata e manda pra lista que vai ser enviada na camada DAL*/
        Date HoraAtual = new Date();
        String HoraAtualFormatada = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(HoraAtual);
        listaDados.add(HoraAtualFormatada);
        
        
        /*Instancia a camada DAL*/
        DadosDAO dados = new DadosDAO();
        dados.salvarDados(listaDados);
        
        System.out.println(dados.mensagem);
       
    }
    
    
}
