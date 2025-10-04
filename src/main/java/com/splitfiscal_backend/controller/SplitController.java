package com.splitfiscal_backend.controller;

import com.splitfiscal_backend.model.NotaFiscal;
import com.splitfiscal_backend.model.TransacaoRequest;
import com.splitfiscal_backend.service.NotaFiscalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/split")
public class SplitController {

    @Autowired
    private NotaFiscalService notaFiscalService;

    @PostMapping("/processar")
    public ResponseEntity<NotaFiscal> processarSplit(@RequestBody TransacaoRequest req) {
        // Chama o serviço para processar a nota e salvar no banco
        NotaFiscal notaProcessada = notaFiscalService.processarNotaFiscal(req.getValorTotal());
        return ResponseEntity.ok(notaProcessada);
    }

    /**
     * Endpoint para buscar todas as notas fiscais processadas.
     * Retorna uma lista de todas as notas fiscais salvas no banco de dados.
     * @return ResponseEntity com a lista de NotaFiscal
     */
    @GetMapping("/notas-fiscais")
    public ResponseEntity<List<NotaFiscal>> buscarTodasNotasFiscais() {
        // Chama o serviço para buscar todas as notas
        List<NotaFiscal> notasFiscais = notaFiscalService.buscarTodasNotasFiscais();
        return ResponseEntity.ok(notasFiscais);
    }

    /**
     * Endpoint para buscar uma nota fiscal específica por ID.
     * Retorna a nota fiscal se encontrada, ou uma resposta 404 (Not Found) se não.
     * @param id O ID da nota fiscal a ser buscada.
     * @return ResponseEntity com a NotaFiscal encontrada ou uma resposta 404.
     */
    @GetMapping("/notas-fiscais/{id}")
    public ResponseEntity<NotaFiscal> buscarNotaFiscalPorId(@PathVariable Long id) {
        return notaFiscalService.buscarNotaFiscalPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para deletar uma nota fiscal pelo ID.
     * Retorna uma resposta 204 (No Content) se a nota fiscal for deletada com sucesso,
     * ou 404 (Not Found) se não for encontrada.
     * @param id O ID da nota fiscal a ser deletada.
     * @return ResponseEntity indicando o resultado da operação.
     */
    @DeleteMapping("/notas-fiscais/{id}")
    public ResponseEntity<Void> deletarNotaFiscalPorId(@PathVariable Long id) {
        if (notaFiscalService.deletarNotaFiscalPorId(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Endpoint para atualizar uma nota fiscal existente.
     * @param id O ID da nota fiscal a ser atualizada.
     * @param updatedNotaFiscal O objeto NotaFiscal com os dados atualizados.
     * @return ResponseEntity com a NotaFiscal atualizada se for bem-sucedida, ou 404 (Not Found) se não.
     */
    @PutMapping("/notas-fiscais/{id}")
    public ResponseEntity<NotaFiscal> atualizarNotaFiscal(@PathVariable Long id, @RequestBody NotaFiscal updatedNotaFiscal) {
        return notaFiscalService.atualizarNotaFiscal(id, updatedNotaFiscal)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
