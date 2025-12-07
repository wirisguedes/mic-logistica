package logistica.service;

import logistica.model.AtualizacaoEnvioPedido;
import logistica.model.StatusPedido;
import logistica.publisher.EnvioPedidoPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class EnvioPedidoService {

    private final EnvioPedidoPublisher envioPedidoPublisher;

    public void enviar(Long codigoPedido, String urlNotaFiscal) {

        var codigoRastreio = gerarCodigoRastreio();

        var atualizacaoRepresentation =
                new AtualizacaoEnvioPedido(
                        codigoPedido,
                        StatusPedido.ENVIADO,
                        codigoRastreio
                );

        envioPedidoPublisher.enviar(atualizacaoRepresentation);
    }

    private String gerarCodigoRastreio(){

        var radom = new Random();

        char letra1 = (char) ('A' + radom.nextInt(26));
        char letra2 = (char) ('A' + radom.nextInt(26));
        int numeros = 10000000 + radom.nextInt(90000000);

        return "" + letra1 + letra2 + numeros + "BR";
    }
}
