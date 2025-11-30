Feature: Login con credenciales inválidas

Scenario: Intentar login con usuario y contraseña inválidos
    Given que estoy en la página de login de Spotify
    When ingreso un correo ficticio "falso@ejemplo.com" y contraseña "wrongpass"
    Then debería mostrarse un mensaje de error indicando credenciales inválidas
