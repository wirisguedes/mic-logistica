package logistica.subscriber.representation;

import logistica.model.StatusPedido;

public record AtualizacaoFaturamentoRepresentation(Long codigo, StatusPedido status, String urlNotaFiscal) {
}
