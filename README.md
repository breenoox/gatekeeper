# Gatekeeper 

<div align="center">
 <h2> Sumário</h2>
  <a href="#descrição-do-projeto">Descrição do projeto</a> -
  <a href="#ferramentas-utilizadas">Ferramentas utilizadas</a> - 
  <a href="#guia-de-implantação">Guia de implantação</a> -
  <a href="#desenvolvedores">Desenvolvedores</a>
</div>

## Descrição do projeto

<p align="justify">
Spring Boot starter para rate limiting distribuído usando Redis (AOP + annotation).
  
</p>

## Funcionalidades

`Funcionalidade 1:` Rate limiting distribuído para Spring Boot usando Redis (compatível com múltiplas instâncias da aplicação).

`Funcionalidade 2:` Anotação @RateLimit para aplicar limites de requisições diretamente em endpoints/métodos (integração via Spring AOP).

`Funcionalidade 3:` Auto-configuração (Spring Boot Starter): basta adicionar a dependência no projeto que os beans/configurações são carregados automaticamente (sem @Import).

`Funcionalidade 4:` Resposta automática quando exceder o limite (ex.: HTTP 429 / Too Many Requests), com mensagem/customização (se você implementou).

## Ferramentas utilizadas
<div style="display: flex; gap: 15px">
<a href="https://www.java.com" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" alt="Java" width="40" height="40"/> 
</a>

<a href="https://spring.io/" target="_blank"> 
    <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/spring/spring-original.svg" alt="Spring" width="40" height="40"/> 
</a>

<a href="https://www.postman.com/" target="_blank"> 
    <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/postman/postman-original.svg" alt="Postman" width="40" /> 
</a>

<a href="https://www.docker.com/" target="_blank">
    <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/docker/docker-plain.svg" width="40"/>
</a>

  <a href="https://www.lua.org/" target="_blank">
      <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/lua/lua-original.svg" alt="Lua" width="40"/>
  </a>

  <a href="https://redis.io/" target="_blank">
      <img src="https://cdn.jsdelivr.net/gh/devicons/devicon@latest/icons/redis/redis-original.svg" alt="Redis" width="40"/>
  </a>

</div>

## Guia de implantação

Antes de começar, tenha instalado na sua máquina:
- [Git](https://git-scm.com/)
- [Java 21+](https://adoptium.net/)
- (Opcional, para Redis local) [Docker](https://www.docker.com/)

### 1) Clonar o repositório
```bash
git clone https://github.com/breenoox/gatekeeper.git
cd gatekeeper
```

### 2) Subir o Redis (opcional, recomendado para testar local)
Na raiz do projeto, se você tiver Docker:
```bash
docker compose up -d
```

> Se você não for usar Docker, apenas garanta que existe um Redis rodando e acessível.

### 3) Build/instalação local do starter
Para compilar e instalar no seu Maven local (`~/.m2`):
```bash
./mvnw clean install
```

### 4) Usar o starter em outro projeto Spring Boot
No `pom.xml` do seu projeto, adicione a dependência:
```xml
<dependency>
  <groupId>com.github.breenoox</groupId>
  <artifactId>gatekeeper-spring-boot-starter</artifactId>
  <version>0.0.1-SNAPSHOT</version>
</dependency>
```

### 5) Configurar o Redis no projeto consumidor
Exemplo de `application.properties`:
```properties
spring.data.redis.host=localhost
spring.data.redis.port=6379
```

### 6) Rodar a aplicação
Inicie sua aplicação Spring Boot normalmente e aplique a anotação `@RateLimit` nos endpoints/métodos que deseja limitar.

## Desenvolvedores

<div align="center">
  <table>
    <tr>
      <td align="center">
        <img src="https://avatars.githubusercontent.com/breenoox" width="120px" alt="Foto no GitHub"/><br/>
        <b>Breno Barbosa</b><br/><br/>
        <a href="https://www.linkedin.com/in/brenobarbosa22/" target="_blank" rel="noopener noreferrer">
          <img src="https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white" height="20" alt="LinkedIn"/>
        </a>
        <a href="https://github.com/breenoox" target="_blank" rel="noopener noreferrer">
          <img src="https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white" height="20" alt="GitHub"/>
        </a>
      </td>
    </tr>
  </table>
</div>
