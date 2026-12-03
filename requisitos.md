# V0.1 - MVP

# REQUISITOS FUNCIONAIS
[X] 1. O sistema deve permitir a busca da cidade por CLI

# REQUISITOS NÃO FUNCIONAIS

[X] 1.1 O sistema deve retornar requisições em tempo de resposta de menos de 2s
[X] 1.2 O sistema deve permitir que o usuário retorne na linguagem desejada, se disponível na API.

# V0.2 - Tratamento de Erros e Regras de Negócio

# REQUISITOS FUNCIONAIS
[] 1. O sistema deve retornar o usuário ao menu caso com uma mensagem, caso a cidade não exista.
[] 2. Em caso de cidades com nomes iguais, exibir a localidade delas e permitir que o usuário escolha qual ele quer.
# REQUISITOS NÃO FUNCIONAIS
[] 1.1 Cidades com nomes ou caracteres inválidos são exibidas com mensagem de erro.
[] 1.2 Em caso de null, retornar mensagem de erro.
[] 2. O sistema deve mostrar onde a cidade fica.

# V0.3 - Refinamentos

# REQUISITOS FUNCIONAIS
[] 1. Adaptar o código para rodar em um menu
[] 2. O sistema deve exibir um relatório legível
[] 3. O sistema deve permitir que o usuário consulte a previsão do tempo de até 7 dias, disponível na API
