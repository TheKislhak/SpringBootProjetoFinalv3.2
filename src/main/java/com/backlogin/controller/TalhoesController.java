package com.backlogin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin; // Import necessário
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backlogin.entities.Talhoes; // Certifique-se que o pacote está correto
import com.backlogin.service.TalhoesService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/talhao")
@CrossOrigin(origins = "http://localhost:3000") // PERMITE O ACESSO DO FRONTEND
public class TalhoesController {

    @Autowired
    private final TalhoesService talhoesService;

    public TalhoesController(TalhoesService talhoesService) {
        this.talhoesService = talhoesService;
    }

    // Método POST para criar um novo talhão
    // Responde em POST http://localhost:8080/talhao
    @PostMapping
    public ResponseEntity<Talhoes> criarTalhao(@RequestBody @Valid Talhoes talhoes) {
        Talhoes novoTalhoes = talhoesService.salvarTalhoes(talhoes);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTalhoes);
    }

    // Método GET para buscar um talhão por ID
    // Responde em GET http://localhost:8080/talhao/{idTalhao}
    @GetMapping("/{idTalhao}")
    public ResponseEntity<Talhoes> buscarTalhoesId(@PathVariable Long idTalhao) { // idTalhao com 'i' minúsculo para consistência
        Talhoes talhoes = talhoesService.buscarTalhoesPorId(idTalhao);
        if (talhoes != null) {
            return ResponseEntity.ok(talhoes);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Método GET para buscar TODOS os talhões
    // Responde em GET http://localhost:8080/talhao
    @GetMapping
    public ResponseEntity<List<Talhoes>> buscarTodosTalhoes() {
        List<Talhoes> talhoes = talhoesService.buscarTodosTalhoes();
        return ResponseEntity.ok(talhoes);
    }

    // Método PUT para atualizar um talhão
    // Responde em PUT http://localhost:8080/talhao/{idTalhao}
    @PutMapping("/{idTalhao}")
    public ResponseEntity<Talhoes> alterarTalhoes(@PathVariable Long idTalhao, @RequestBody @Valid Talhoes talhoes) { // idTalhao com 'i' minúsculo
        Talhoes atualizaTalhoes = talhoesService.atualizarTalhoes(idTalhao, talhoes);
        if (atualizaTalhoes != null) {
            return ResponseEntity.ok(atualizaTalhoes);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // -----------------------------------------------------------------
    // NOVO MÉTODO: DELETE para apagar um talhão por ID
    // Responde em DELETE http://localhost:8080/talhao/{idTalhao}
    // -----------------------------------------------------------------
    @DeleteMapping("/{idTalhao}")
    public ResponseEntity<Void> apagarTalhao(@PathVariable Long idTalhao) { // idTalhao com 'i' minúsculo, retorno Void
        boolean apagado = talhoesService.apagarTalhoes(idTalhao);
        if (apagado) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}