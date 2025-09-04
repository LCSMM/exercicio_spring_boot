package br.pucrs.lucasmerlini.exercicio_sb;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/biblioteca")
public class ExemploController {
 	@GetMapping("/")
 	public String getMensagemInicial() {
 		return "Aplicacao Spring-Boot funcionando!";
 	}
 	@GetMapping("/livros")
 	public String getLivros() {
 		return "Endpoint de livros...";
 	}

}