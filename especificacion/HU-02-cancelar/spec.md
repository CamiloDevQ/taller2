# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio que ya no voy a usar **para** liberar el espacio y poder aprovecharlo en otro horario.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que un estudiante tiene una reserva activa, cuando solicita cancelarla cumpliendo con la anticipación mínima permitida, entonces el sistema cancela la reserva.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?]
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
- **CA-07 · Cancelación tardía.** Dado que un estudiante tiene una reserva activa, cuando solicita cancelarla sin cumplir con la anticipación mínima permitida, entonces el sistema rechaza la cancelación con el mensaje «No se puede cancelar la reserva con menos anticipación de la permitida».
- **CA-08 · Reserva de otra persona.** Dado que existe una reserva activa a nombre de otro estudiante, cuando un estudiante intenta cancelarla, entonces el sistema debe validar si el usuario es el dueño de la reserva.
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]
- **CA-09 · Reserva inexistente.** Dado que no existe una reserva con el identificador indicado, cuando un estudiante solicita cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificar o reprogramar la fecha, hora o laboratorio de una reserva existente (solo se permite cancelar).

