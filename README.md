## Company API

API desenvolvida com Spring Boot, implementando um CRUD completo para gerenciar funcionários e departamentos de uma empresa.

#### Tecnologias Utilizadas

  - Java 17
  - Spring Boot 3.x
  - H2 (para desenvolvimento) / PostgreSQL (para produção)
  
#### Endpoints Disponíveis

###### Funcionários

- GET /employees: Retorna a lista de todos os funcionários.

- POST /employees: Cria um novo funcionário.

- GET /employees/{id}: Retorna os detalhes de um funcionário específico.

- PUT /employees/{id}: Atualiza as informações de um funcionário.

- DELETE /employees/{id}: Remove um funcionário.

###### Departamentos

- GET /departments: Retorna a lista de todos os departamentos.

- POST /departments: Cria um novo departamento.

- GET /departments/{id}: Retorna os detalhes de um departamento específico.

- PUT /departments/{id}: Atualiza as informações de um departamento.

- DELETE /departments/{id}: Remove um departamento.

#### Testes

Para testar a API, você pode usar ferramentas como Postman. Certifique-se de enviar os dados no formato JSON correto, especialmente para campos como datas (dd-MM-yyyy).
