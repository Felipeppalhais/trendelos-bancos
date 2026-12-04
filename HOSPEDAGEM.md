# Trendelos – projeto unificado (site + backend)

Agora é **um projeto só**: o site (HTML/CSS/imagens) está em `src/main/resources/static`
e o Spring Boot serve tudo na mesma porta.

- Site: `http://localhost:8080/`  (abre `index.html`)
- API:  `http://localhost:8080/api/...`

## Variáveis de ambiente (em qualquer hospedagem)
| Variável      | Exemplo |
|---------------|---------|
| `DB_URL`      | `jdbc:mysql://HOST:3306/trendelos?useSSL=true&serverTimezone=America/Sao_Paulo&characterEncoding=UTF-8` |
| `DB_USERNAME` | usuário do MySQL |
| `DB_PASSWORD` | senha do MySQL |
| `PORT`        | a hospedagem define sozinha |

## Passo a passo (Render, Railway, Fly.io, etc. – usam o Dockerfile)
1. Suba esta pasta para um repositório no GitHub.
2. Crie um banco MySQL na hospedagem (ou use PlanetScale/Aiven/Railway MySQL).
3. Execute o `novo.sql` nesse banco (cria as tabelas – o Spring usa `ddl-auto=none`).
4. Crie um "Web Service" apontando para o repositório (ele detecta o `Dockerfile`).
5. Configure `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`.
6. Deploy. O site abre na URL gerada.

## Rodar localmente
    ./mvnw spring-boot:run

## Inscrição de planos ligada ao banco
O formulário de `pagamento_de_planos.html` envia os dados para `POST /api/inscricoes`
(cria o cliente pelo CPF e registra a matrícula como "Pendente").
- Backend e site juntos: não precisa configurar nada.
- Site no Netlify + backend em outro endereço: edite `API_BASE` no arquivo `api.js`
  (ex.: `const API_BASE = 'https://seu-backend.onrender.com';`).
- Sem backend no ar, o site continua funcionando em modo demonstração.
- Os nomes dos planos e das unidades do site precisam existir no banco (tabelas `plano` e `unidade`).

## Banco de dados
O backend cria as tabelas e os dados iniciais sozinho ao iniciar (`src/main/resources/schema.sql`).
O arquivo `banco/trendelos.sql` é uma cópia para quem quiser importar manualmente.

**Tudo junto (banco + backend + site) com Docker:**
    docker compose up -d --build
Abra http://localhost:8080. Os dados ficam no volume `trendelos-dados` e não se perdem ao desligar.
Para parar: `docker compose down` (os dados continuam). Para apagar os dados também: `docker compose down -v`.

**Só o banco (para rodar o backend pelo VS Code):**
    docker compose up -d mysql
    DB_PASSWORD=trendelos ./mvnw spring-boot:run

## Colocar no ar com Railway (site + backend + MySQL no mesmo lugar)
1. Suba esta pasta para um repositório no GitHub.
2. No Railway: **New Project → Deploy from GitHub repo** (ele usa o `Dockerfile`).
3. No mesmo projeto: **+ New → Database → MySQL**.
4. No serviço do backend → **Variables**, crie 4 variáveis de referência ao MySQL
   (nome do serviço do banco entre chaves; confira na tela):
   `MYSQLHOST=${{MySQL.MYSQLHOST}}`, `MYSQLPORT=${{MySQL.MYSQLPORT}}`,
   `MYSQLDATABASE=${{MySQL.MYSQLDATABASE}}`, `MYSQLUSER=${{MySQL.MYSQLUSER}}`, `MYSQLPASSWORD=${{MySQL.MYSQLPASSWORD}}`.
   (O backend já lê esses nomes sozinho; `DB_URL/DB_USERNAME/DB_PASSWORD` continuam funcionando se preferir.)
5. **Não precisa importar SQL**: ao iniciar, o backend cria as tabelas e os dados iniciais sozinho (`src/main/resources/schema.sql`).
6. No serviço do backend → **Settings → Networking → Generate Domain**. Esse endereço abre o site completo.
