package com.petfriends.agendamento.domain.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record PrescricaoEmitida(
        UUID consultaId,
        UUID produtoId,
        int quantidade,
        LocalDateTime dataHora
) {
}
