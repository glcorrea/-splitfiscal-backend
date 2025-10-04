package com.splitfiscal_backend.service;

import com.splitfiscal_backend.model.SplitResponse;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável por calcular os valores do IBS e CBS.
 * A anotação @Service faz com que o Spring gerencie este componente,
 * permitindo a injeção de dependência em outras classes.
 */
@Service
public class CalculadoraTributariaService {

    /**
     * Calcula os impostos IBS e CBS e o valor líquido de uma transação.
     *
     * @param valorTotal O valor total da transação a ser processada.
     * @return um objeto SplitResponse com os valores calculados.
     */
    public SplitResponse calcular(double valorTotal) {
        // Alíquotas baseadas no exemplo fornecido.
        double ibs = valorTotal * 0.10; // Exemplo: 10% de IBS
        double cbs = valorTotal * 0.09; // Exemplo: 9% de CBS
        double valorLiquido = valorTotal - (ibs + cbs);

        SplitResponse resp = new SplitResponse();
        resp.setIbs(ibs);
        resp.setCbs(cbs);
        resp.setValorLiquido(valorLiquido);
        resp.setTotal(valorTotal);
        return resp;
    }
}
