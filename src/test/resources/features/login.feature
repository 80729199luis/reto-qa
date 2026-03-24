# language: es
Característica: Login de Usuario
  Como usuario registrado de Contact List
  Quiero poder iniciar sesión en la aplicación
  Para acceder a mi lista de contactos

  Antecedentes:
    Dado el usuario navega a la página de login

  @smoke @login
  Escenario: Login exitoso con credenciales válidas
    Cuando el usuario ingresa el email "laguniq@hotmail.com"
    Y el usuario ingresa el password "80729199luis"
    Y el usuario hace clic en el botón Submit
    Entonces el usuario debería ser redirigido a la página de contactos
    Y el usuario debería ver el botón de Logout

  @login @negative
  Escenario: Login fallido con password incorrecto
    Cuando el usuario ingresa el email "laguniq@hotmail.com"
    Y el usuario ingresa el password "ContraseñaIncorrecta123"
    Y el usuario hace clic en el botón Submit
    Entonces el usuario debería ver un mensaje de error
    Y el usuario NO debería ser redirigido

  @login @negative
  Escenario: Login con campos vacíos
    Cuando el usuario deja el email vacío
    Y el usuario deja el password vacío
    Y el usuario hace clic en el botón Submit
    Entonces el usuario debería ver un mensaje de error