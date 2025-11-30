Feature: Navegación a playlists populares

Scenario: Navegar a Top listas
    Given que estoy logueado (puedes usar una cuenta de prueba o simularlo)
    When navego a "Explorar -> Top listas"
    Then debería visualizar playlists públicas como "Top 50 - Global"
