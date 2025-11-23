package com.petfriends.agendamento.domain.model;

import com.petfriends.agendamento.domain.events.PrescricaoEmitida;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.AbstractAggregateRoot;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "consultas")
@Getter
@NoArgsConstructor
public class Consulta extends AbstractAggregateRoot<Consulta> {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private LocalDateTime dataHorario;

    @Column(nullable = false)
    private UUID veterinarioId;


    @Column(nullable = false)
    private UUID clienteId;

    @Enumerated(EnumType.STRING)
    private StatusConsulta status;


    public Consulta(LocalDateTime dataHorario, UUID veterinarioId, UUID clienteId) {
        this.dataHorario = dataHorario;
        this.veterinarioId = veterinarioId;
        this.clienteId = clienteId;
        this.status = StatusConsulta.AGENDADA;
    }


    public void prescreverMedicamento(UUID produtoId, int quantidade) {


        if (this.status != StatusConsulta.EM_ANDAMENTO) {
            throw new IllegalStateException("A consulta deve estar em andamento para realizar prescrições.");
        }


        var evento = new PrescricaoEmitida(
                this.id,
                produtoId,
                quantidade,
                LocalDateTime.now()
        );

        this.registerEvent(evento);
    }

    public enum StatusConsulta {
        AGENDADA, EM_ANDAMENTO, CONCLUIDA, CANCELADA
    }
}
