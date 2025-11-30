Feature: Búsqueda de canciones/artistas
    Como usuario de Spotify Web
    Quiero buscar artistas o canciones
    Para validar que se muestran resultados relevantes

Scenario: Buscar el término "Coldplay"
    Given que estoy en la página principal de Spotify Web
    When busco el término "Coldplay"
    Then debería visualizar resultados relacionados con "Coldplay"
