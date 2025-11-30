<!-- # Prueba Técnica QA Automatizador – Castor

Proyecto de automatización (Serenity BDD + Screenplay + Selenium + Cucumber)
que cubre los escenarios solicitados sobre Spotify Web.

## Requerimientos
- JDK 11
- Maven 3.6+
- Google Chrome (o configurar otro driver en serenity.conf)

## Instrucciones
1. Clonar el repo o copiar este proyecto.
2. Ejecutar:
mvn clean verify

Copiar código
1. Abrir reporte:
target/site/serenity/index.html

Copiar código

## Contenido
- Escenarios: search, login inválido, playlists
- Screenplay pattern (Pages, Tasks, Questions)
- GitHub Actions workflow para CI

## Notas
- `src/test/resources/credentials.properties` contiene valores de ejemplo.
- Para login real, reemplazar credenciales o simular sesión.
- Este proyecto está listo para entregarse a Castor; ajusta locators si se actualiza la UI de Spotify. -->