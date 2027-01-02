Feature: Busqueda sin resultados en Steam

Scenario: Buscar un texto inexistente y verificar que no hay resultados
    
Given the user is in the Steam store for negative search
When the user enters "asdfghjkl123456" in the search bar
And the user submits the search
Then a message indicating no results were found should be displayed