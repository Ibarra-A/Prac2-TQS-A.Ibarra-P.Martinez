Feature: Filtrar juegos gratuitos en Steam

Scenario: Aplicar el filtro de juegos gratuitos y comprobar el primer resultado

Given the user is in the Steam search page to filter free games
When the user selects the Free to Play filter
Then the first game displayed should be free