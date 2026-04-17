/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.xtech.gerenciamento.Controller;

import com.xtech.gerenciamento.model.FuncionarioBEAN;
import com.xtech.gerenciamento.service.FuncionarioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Aluno
 */
@Controller
public class FuncionarioController {
    
    @Autowired 
    private FuncionarioService service;
    
    @GetMapping("/funcionarios")
    public String getFuncionarios(Model model){
        List<FuncionarioBEAN> lista = service.lerTodos();
        model.addAttribute("lista", lista);
        return "funcionarios";
    }
      
    @GetMapping("/perfil")
    public String getId(@RequestParam Integer id, Model model){
       FuncionarioBEAN funcionario = service.LerId(id);
        model.addAttribute("id",funcionario);
        return "perfil";    
    }
    
     @GetMapping("/adicionarnovo")
     public String adicionarnovo(Model model){
         FuncionarioBEAN funcionario = new FuncionarioBEAN();
         model.addAttribute("funcionario", funcionario);
      return "adicionarnovo";   
    }
    
    
    @PostMapping("/salvar")
    public String salvarDados(@ModelAttribute FuncionarioBEAN funcionario) {
        service.salvar(funcionario); 
        return "redirect:/funcionarios";
    }
   @PostMapping("/criar")
    public String criarUsuario(@ModelAttribute FuncionarioBEAN criar) {
        service.criar(criar); 
        return "redirect:/funcionarios";
    }
    
    
    
}


