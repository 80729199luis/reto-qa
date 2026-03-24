# language: es

Característica: API de Contactos

  @api
  Escenario: Obtener lista de contactos después de login
    Dado que me autentico con credenciales válidas
    Cuando solicito la lista de contactos
    Entonces el código de respuesta debe ser 200