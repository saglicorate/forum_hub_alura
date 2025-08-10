# 🚀 Fórum Hub - API REST

Uma API REST robusta para gerenciamento de fóruns de discussão, construída com Spring Boot e Java 21.

## 🛡️ **IMPORTANTE - Segurança**

⚠️ **ANTES de fazer deploy ou subir para GitHub:**

1. **NUNCA** commite o arquivo `application.properties` com credenciais reais
2. **SEMPRE** use o arquivo `application-example.properties` como template
3. **GERE** uma nova chave JWT secreta para cada ambiente
4. **REMOVA** dados de teste antes do deploy em produção

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.4**
- **Spring Security** com JWT
- **Spring Data JPA**
- **PostgreSQL**
- **Flyway Migration**
- **Lombok**
- **Maven**

## 📋 Pré-requisitos

- Java 21 ou superior
- Maven 3.6+
- PostgreSQL 12+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## ⚙️ Configuração

### 1. **Configuração do Banco de Dados**

```sql
-- Conecte ao PostgreSQL e execute:
CREATE DATABASE forumhub;
```

### 2. **Configuração da Aplicação**

**IMPORTANTE**: Copie o arquivo de exemplo e configure suas credenciais:

```bash
# Copie o arquivo de exemplo
cp src/main/resources/application-example.properties src/main/resources/application.properties

# Edite o arquivo com suas credenciais
```

Configure as seguintes propriedades no `application.properties`:

```properties
# Banco de dados
spring.datasource.username=seu_usuario_aqui
spring.datasource.password=sua_senha_aqui

# JWT (GERE UMA NOVA CHAVE!)
jwt.secret=sua_chave_secreta_muito_segura_aqui
```

### 3. **Executar a Aplicação**

```bash
# Usando Maven Wrapper
./mvnw spring-boot:run

# Ou usando Maven instalado
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## 🔐 Autenticação

### **Criar Usuário**
```http
POST /usuarios
Content-Type: application/json

{
    "login": "usuario",
    "senha": "senha123",
    "nome": "Nome do Usuário",
    "email": "usuario@email.com"
}
```

### **Login**
```http
POST /auth/login
Content-Type: application/json

{
    "login": "usuario",
    "senha": "senha123"
}
```

**Resposta:**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "type": "Bearer"
}
```

**Use o token em todas as requisições protegidas:**
```
Authorization: Bearer SEU_TOKEN_AQUI
```

## 📚 Endpoints da API

### **Usuários**
- `POST /usuarios` - Criar usuário (público)

### **Autenticação**
- `POST /auth/login` - Login (público)
- `POST /auth/register` - Registro (público)

### **Tópicos** (protegidos por JWT)
- `POST /topicos` - Criar tópico
- `GET /topicos` - Listar tópicos (com paginação e filtros)
- `GET /topicos/{id}` - Buscar tópico por ID
- `PUT /topicos/{id}` - Atualizar tópico (apenas autor)
- `DELETE /topicos/{id}` - Deletar tópico (apenas autor, exclusão lógica)
- `GET /topicos/cursos` - Listar cursos disponíveis

### **Parâmetros de Filtro para GET /topicos**
- `page` - Número da página (padrão: 0)
- `size` - Tamanho da página (padrão: 20)
- `curso` - Filtrar por curso
- `status` - Filtrar por status (ABERTO, RESPONDIDO, FECHADO, SOLUCIONADO)
- `autor` - Filtrar por autor (login)

## 🗄️ Estrutura do Banco de Dados

### **Tabela: usuarios**
- `id` - Chave primária
- `login` - Login único
- `senha` - Senha criptografada (BCrypt)
- `nome` - Nome completo
- `email` - Email único
- `ativo` - Status ativo/inativo
- `data_criacao` - Data de criação
- `data_atualizacao` - Data de última atualização

### **Tabela: topicos**
- `id` - Chave primária
- `titulo` - Título do tópico
- `mensagem` - Conteúdo da mensagem
- `data_criacao` - Data de criação
- `data_atualizacao` - Data de última atualização
- `status` - Status do tópico (enum)
- `ativo` - Status ativo/inativo
- `curso` - Nome do curso
- `autor_id` - Referência ao usuário autor

## 🔒 Recursos de Segurança

- **JWT Authentication** - Tokens seguros e expiráveis
- **BCrypt** - Criptografia de senhas
- **Spring Security** - Configuração robusta de segurança
- **Validação de Dados** - Validação de entrada com Bean Validation
- **Autorização** - Usuários só podem editar/deletar seus próprios tópicos

## ✅ Validações Implementadas

- **Tópicos únicos**: Não é possível criar tópicos com mesmo título e mensagem
- **Campos obrigatórios**: Validação de campos obrigatórios
- **Tamanhos**: Validação de tamanhos mínimos e máximos
- **Formato de email**: Validação de formato de email válido

## 🚨 Tratamento de Erros

A API retorna mensagens de erro padronizadas:

```json
{
    "status": 400,
    "message": "Mensagem de erro descritiva",
    "timestamp": "2025-08-10T19:30:00"
}
```

**Códigos de Status:**
- `200` - Sucesso
- `201` - Criado
- `204` - Sem conteúdo (deletado)
- `400` - Requisição inválida
- `401` - Não autorizado
- `403` - Acesso negado
- `404` - Não encontrado
- `500` - Erro interno

## 🧪 Testando a API

### **Usando Postman**

1. **Importe** a coleção de testes (se disponível)
2. **Configure** as variáveis de ambiente
3. **Execute** os testes na ordem correta

### **Usando cURL**

```bash
# Criar usuário
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{"login":"teste","senha":"123456","nome":"Teste","email":"teste@email.com"}'

# Login
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"login":"teste","senha":"123456"}'
```

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── com/alura/forumhub/
│   │       ├── config/          # Configurações
│   │       ├── controller/      # Controladores REST
│   │       ├── dto/            # Data Transfer Objects
│   │       ├── exception/      # Tratamento de exceções
│   │       ├── model/          # Entidades JPA
│   │       ├── repository/     # Repositórios
│   │       ├── security/       # Configurações de segurança
│   │       ├── service/        # Lógica de negócio
│   │       └── validation/     # Validações customizadas
│   └── resources/
│       ├── db/migration/       # Scripts Flyway
│       ├── application.properties
│       └── application-example.properties
```

## 🚀 Deploy

### **Para Desenvolvimento**
```bash
./mvnw spring-boot:run
```

### **Para Produção**
```bash
./mvnw clean package
java -jar target/forumhub-0.0.1-SNAPSHOT.jar
```

## 🔧 Configurações de Ambiente

### **Desenvolvimento**
- `spring.profiles.active=dev`
- Logs detalhados
- H2 ou PostgreSQL local

### **Produção**
- `spring.profiles.active=prod`
- Logs mínimos
- PostgreSQL de produção
- Chave JWT forte e única

## 📝 Notas de Desenvolvimento

- **Flyway**: As migrações são executadas automaticamente na inicialização
- **JPA**: Configurado para validação automática do schema
- **Security**: JWT com expiração configurável
- **Validação**: Bean Validation com mensagens customizadas

## 🤝 Contribuindo

1. Fork o projeto
2. Crie uma branch para sua feature
3. Commit suas mudanças
4. Push para a branch
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.

## 🆘 Suporte

Se encontrar problemas:
1. Verifique os logs da aplicação
2. Confirme as configurações do banco
3. Verifique se todas as dependências estão instaladas
4. Abra uma issue no GitHub

---

**Desenvolvido com ❤️ usando Spring Boot e Java**
