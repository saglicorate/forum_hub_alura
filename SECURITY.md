# 🛡️ Guia de Segurança - Fórum Hub

## ⚠️ **ATENÇÃO: CREDENCIAIS E SEGURANÇA**

Este documento contém informações importantes sobre segurança que **DEVEM** ser seguidas antes de fazer deploy ou subir o projeto para GitHub.

## 🔐 **Configurações Sensíveis**

### **1. Arquivo application.properties**

**NUNCA** commite o arquivo `src/main/resources/application.properties` com credenciais reais!

Este arquivo contém:
- Credenciais do banco de dados
- Chave secreta JWT
- Configurações de produção

### **2. O que fazer antes do commit:**

1. **Renomeie** o arquivo atual:
   ```bash
   mv src/main/resources/application.properties src/main/resources/application.properties.backup
   ```

2. **Use o arquivo de exemplo**:
   ```bash
   cp src/main/resources/application-example.properties src/main/resources/application.properties
   ```

3. **Configure** com suas credenciais locais

4. **Adicione ao .gitignore** (já feito):
   ```
   src/main/resources/application.properties
   ```

## 🔑 **Chaves JWT**

### **Gere uma nova chave JWT para cada ambiente:**

```bash
# Exemplo de chave segura (64 caracteres)
openssl rand -base64 64

# Ou use um gerador online de chaves seguras
# https://generate-secret.vercel.app/64
```

### **Exemplo de chave segura:**
```properties
jwt.secret=K8s9mN2pQ7rT4vX1wZ5aB8cE3fG6hI9jL0mN4pQ7rT1vX5wZ8aB2cE6fG9hI3jL
```

## 🗄️ **Banco de Dados**

### **Credenciais de Desenvolvimento:**
```properties
spring.datasource.username=seu_usuario_dev
spring.datasource.password=sua_senha_dev
```

### **Credenciais de Produção:**
```properties
spring.datasource.username=usuario_producao
spring.datasource.password=senha_muito_forte_producao
```

## 🚀 **Deploy Seguro**

### **1. Desenvolvimento Local:**
- Use credenciais locais
- Chave JWT simples (não compartilhada)
- Logs detalhados

### **2. Staging/Teste:**
- Credenciais de teste
- Chave JWT diferente da produção
- Logs moderados

### **3. Produção:**
- Credenciais fortes e únicas
- Chave JWT muito segura e única
- Logs mínimos
- HTTPS obrigatório

## 🔍 **Verificação de Segurança**

### **Antes de fazer commit, verifique:**

- [ ] `application.properties` está no `.gitignore`
- [ ] `application-example.properties` está commitado
- [ ] Nenhuma senha real está no código
- [ ] Nenhuma chave JWT real está no código
- [ ] Dados de teste foram removidos
- [ ] Logs não contêm informações sensíveis

### **Comandos de verificação:**

```bash
# Verificar se application.properties está sendo ignorado
git status --ignored

# Verificar se há credenciais no código
grep -r "password" src/ --exclude-dir=target
grep -r "senha" src/ --exclude-dir=target
grep -r "jwt.secret" src/ --exclude-dir=target
```

## 🚨 **Riscos de Segurança**

### **O que pode acontecer se você commitar credenciais:**

1. **Exposição pública** de credenciais
2. **Acesso não autorizado** ao banco de dados
3. **Comprometimento** de contas de usuário
4. **Violação** de políticas de segurança
5. **Problemas legais** e de compliance

## ✅ **Checklist de Segurança**

### **Antes de cada commit:**
- [ ] Verificar arquivos modificados
- [ ] Confirmar que credenciais não estão expostas
- [ ] Testar localmente se necessário
- [ ] Revisar mensagem de commit

### **Antes de fazer push:**
- [ ] Executar `git status`
- [ ] Verificar se `.gitignore` está funcionando
- [ ] Confirmar que apenas arquivos seguros serão enviados

## 🆘 **Se você acidentalmente commitou credenciais:**

### **1. Imediatamente:**
- Mude as credenciais no banco
- Gere nova chave JWT
- Revogue tokens existentes

### **2. No Git:**
```bash
# Remover do histórico (CUIDADO!)
git filter-branch --force --index-filter \
  "git rm --cached --ignore-unmatch src/main/resources/application.properties" \
  --prune-empty --tag-name-filter cat -- --all

# Forçar push (CUIDADO!)
git push origin --force
```

### **3. Alternativa mais segura:**
- Crie um novo repositório
- Faça commit apenas dos arquivos seguros
- Delete o repositório antigo

## 📚 **Recursos de Segurança**

- [OWASP Top 10](https://owasp.org/www-project-top-ten/)
- [Spring Security Reference](https://docs.spring.io/spring-security/site/docs/current/reference/html5/)
- [JWT Security Best Practices](https://auth0.com/blog/a-look-at-the-latest-draft-for-jwt-bcp/)

## 🤝 **Suporte de Segurança**

Se você encontrar problemas de segurança:
1. **NÃO** abra uma issue pública
2. **Entre em contato** diretamente com a equipe
3. **Use** canais seguros para discussão

---

**Lembre-se: Segurança é responsabilidade de todos! 🛡️**
