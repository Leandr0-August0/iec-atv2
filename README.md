# Projeto Disciplinas - Spring Boot (Simulado)

- Rotas:
  - `GET /disciplinas` - lista todas as disciplinas
  - `GET /disciplinas/{id}` - busca disciplina por id
  - `POST /disciplinas` - cria nova disciplina
- Swagger UI: disponível em `/swagger-ui.html` quando o app estiver rodando localmente.
- Para rodar localmente: `mvn spring-boot:run` (Java 17+)
- Workflow GitHub Actions: `.github/workflows/ci.yml` — executa testes e gera o JAR.
