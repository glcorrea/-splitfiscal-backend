package com.splitfiscal_backend.service;

import com.splitfiscal_backend.model.NotaFiscal;
import com.splitfiscal_backend.model.SplitResponse;
import com.splitfiscal_backend.repository.NotaFiscalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Serviço responsável por toda a lógica de negócio relacionada a NotaFiscal.
 * Inclui o processamento, busca, atualização e exclusão das notas fiscais.
 */
@Service
public class NotaFiscalService {

    @Autowired
    private NotaFiscalRepository notaFiscalRepository;

    @Autowired
    private CalculadoraTributariaService calculadoraService;

    /**
     * Processa a nota fiscal, calcula os impostos e salva a transação no banco de dados.
     * @param valorTotal O valor total da transação.
     * @return A entidade NotaFiscal salva no banco.
     */
    public NotaFiscal processarNotaFiscal(double valorTotal) {
        // Chama o serviço para calcular o split dos impostos
        SplitResponse resultadoSplit = calculadoraService.calcular(valorTotal);

        // Cria a entidade NotaFiscal para salvar no banco de dados
        NotaFiscal notaFiscal = new NotaFiscal();
        notaFiscal.setNumeroNf(UUID.randomUUID().toString().substring(0, 8));
        notaFiscal.setValorTotal(valorTotal);
        notaFiscal.setValorIbs(resultadoSplit.getIbs());
        notaFiscal.setValorCbs(resultadoSplit.getCbs());
        notaFiscal.setValorLiquido(resultadoSplit.getValorLiquido());
        notaFiscal.setDataProcessamento(LocalDateTime.now());
        notaFiscal.setStatusProcessamento("Processada com sucesso");

        // Salva a nota no banco de dados
        return notaFiscalRepository.save(notaFiscal);
    }

    /**
     * Busca todas as notas fiscais salvas no banco de dados.
     * @return Uma lista de todas as notas fiscais.
     */
    public List<NotaFiscal> buscarTodasNotasFiscais() {
        return notaFiscalRepository.findAll();
    }

    /**
     * Busca uma nota fiscal específica por ID.
     * @param id O ID da nota fiscal a ser buscada.
     * @return Um Optional contendo a nota fiscal, se encontrada.
     */
    public Optional<NotaFiscal> buscarNotaFiscalPorId(Long id) {
        return notaFiscalRepository.findById(id);
    }

    /**
     * Deleta uma nota fiscal pelo seu ID.
     * @param id O ID da nota fiscal a ser deletada.
     * @return true se a nota fiscal foi encontrada e deletada, false caso contrário.
     */
    public boolean deletarNotaFiscalPorId(Long id) {
        if (notaFiscalRepository.existsById(id)) {
            notaFiscalRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Atualiza uma nota fiscal existente.
     * @param id O ID da nota fiscal a ser atualizada.
     * @param updatedNotaFiscal O objeto NotaFiscal com os dados atualizados.
     * @return Um Optional contendo a nota fiscal atualizada, se a nota original for encontrada.
     */
    public Optional<NotaFiscal> atualizarNotaFiscal(Long id, NotaFiscal updatedNotaFiscal) {
        return notaFiscalRepository.findById(id)
                .map(notaFiscalExistente -> {
                    // Atualiza os campos relevantes.
                    // O ID e outros campos gerados automaticamente não devem ser alterados.
                    notaFiscalExistente.setNumeroNf(updatedNotaFiscal.getNumeroNf());
                    notaFiscalExistente.setValorTotal(updatedNotaFiscal.getValorTotal());
                    notaFiscalExistente.setValorIbs(updatedNotaFiscal.getValorIbs());
                    notaFiscalExistente.setValorCbs(updatedNotaFiscal.getValorCbs());
                    notaFiscalExistente.setValorLiquido(updatedNotaFiscal.getValorLiquido());
                    notaFiscalExistente.setStatusProcessamento(updatedNotaFiscal.getStatusProcessamento());

                    return Optional.of(notaFiscalRepository.save(notaFiscalExistente));
                })
                .orElse(Optional.empty());
    }
}
