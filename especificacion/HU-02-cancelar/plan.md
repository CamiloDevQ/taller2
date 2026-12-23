# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): Se recibe como parámetro `LocalDateTime ahora` (nunca se usa `LocalDateTime.now()`).
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09):
  - CA-07 (cancelación tardía): `IllegalArgumentException` con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación.».
  - CA-08 (reserva de otra persona): `IllegalArgumentException` con el mensaje «Solo quien hizo la reserva puede cancelarla».
  - CA-09 (reserva inexistente): `IllegalArgumentException` con el mensaje «La reserva no existe.».

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`
