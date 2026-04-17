/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.xtech.gerenciamento.repository;

import com.xtech.gerenciamento.model.FuncionarioBEAN;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Aluno
 */
@Repository
public class FuncionarioDAO {
    
    public List<FuncionarioBEAN> lerTodos(){
        List <FuncionarioBEAN> dados = new ArrayList<>();
        try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("SELECT * FROM funcionario");
            rs = stmt.executeQuery();
            while(rs.next()){
                FuncionarioBEAN funcionario = new FuncionarioBEAN();
                
                funcionario.setId(rs.getInt("id"));
                funcionario.setNome(rs.getString("nome"));
                funcionario.setCargo(rs.getString("cargo"));
                funcionario.setDepartamento(rs.getString("departamento"));
                funcionario.setEmail(rs.getString("email"));
                funcionario.setDataContratacao(rs.getDate("data_contratacao"));
                
                dados.add(funcionario);
            }
        }catch (SQLException e){
           e.printStackTrace();
        }
        return dados;
    }
    
     public FuncionarioBEAN lerId(int id){
        FuncionarioBEAN funcionario = new FuncionarioBEAN();
        try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("SELECT * FROM funcionario WHERE id = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            while(rs.next()){
              
                
                funcionario.setId(rs.getInt("id"));
                funcionario.setNome(rs.getString("nome"));
                funcionario.setCargo(rs.getString("cargo"));
                funcionario.setDepartamento(rs.getString("departamento"));
                funcionario.setEmail(rs.getString("email"));
                funcionario.setDataContratacao(rs.getDate("data_contratacao"));
                
              
            }
        }catch (SQLException e){
           e.printStackTrace();
        }
        return funcionario;
    }
     
     public void salvar(FuncionarioBEAN sl){
     
        try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;

            
            stmt = conn.prepareStatement("UPDATE funcionario SET nome = ?, cargo = ?, departamento = ?, email = ?, data_contratacao = ? WHERE id = ?");
    
           stmt.setString(1, sl.getNome());
           stmt.setString(2, sl.getCargo());     
           stmt.setString(3, sl.getDepartamento());  
           stmt.setString(4, sl.getEmail()); 
           stmt.setDate(5, sl.getDataContratacao());
           stmt.setInt(6, sl.getId());
              
           stmt.executeUpdate();
            
        }catch (SQLException e){
           e.printStackTrace();
        }

     } 
      public void criar(FuncionarioBEAN sl){
     
        try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;

            
            stmt = conn.prepareStatement("INSERT INTO funcionario (nome, cargo, departamento, email, data_contratacao) VALUES (?, ?, ?, ?, ?)");
    
           stmt.setString(1, sl.getNome());
           stmt.setString(2, sl.getCargo());     
           stmt.setString(3, sl.getDepartamento());  
           stmt.setString(4, sl.getEmail()); 
           stmt.setDate(5, sl.getDataContratacao());
          
              
           stmt.executeUpdate();   
            
        }catch (SQLException e){
           e.printStackTrace();
        }

     } 
     
     
     
     
     
     
     
     
     
     
     
     
  
}
