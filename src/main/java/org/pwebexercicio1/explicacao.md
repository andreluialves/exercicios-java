# Explicação - Exercício 1

## O código faz o seguinte:
1. Cria o servidor HTTP na porta 8080. 
2. Cria a rota /products. 
3. Dentro da rota:
4. Faz requisição GET para https://dummyjson.com/products. 
5. Lê todo o JSON retornado. 
6. Com Jackson (JsonNode), pega apenas o array "products". 
7. Converte para string JSON e envia como resposta. 
8. Define Content-Type: application/json.

### Por que é preciso criar um servidor HTTP no código? O que é um servidor HTTP?

**O que é um servidor HTTP?**

Um servidor HTTP é um programa que:

1. fica “rodando em segundo plano”
2. escuta requisições na rede (ex: http://localhost:8080/products)
3. recebe pedidos (requests) de clientes (browser, Postman, frontend)
4. devolve respostas (responses), geralmente em JSON, HTML etc.

**O que acontece quando você acessa `/products`**?

Quando você abre no navegador http://localhost:8080/products o navegador envia uma requisição HTTP: `GET /products`.

Seu servidor Java recebe essa requisição e seu código executa a seguinte lógica:
1. chama API externa (dummyjson.com)
2. processa os dados 
3. Ele devolve uma resposta HTTP:

`[
{ "id": 1, "title": "iPhone", "price": 500 }
]`

**Por que isso é necessário neste exercício?**

Porque o objetivo é simular uma API REST, ou seja:

1. você cria um backend
2. que expõe dados através de rotas (/products)
3. para qualquer cliente acessar

Sem servidor HTTP:

1. você só teria um programa que roda e imprime no console
2. ninguém conseguiria acessar via navegador ou frontend

**Analogia simples**

Pense assim:

| Papel                |     Exemplo real     |
|:---------------------|:--------------------:|
| Servidor HTTP        |     Restaurante      |
| Endpoint (/products) |       Cardápio       |
| Request              |  Pedido do cliente   |
| Response             |     Prato servido    |

Sem o restaurante (servidor), não existe como fazer pedidos.

**Neste caso (Java puro)**

Está sendo usando:

`HttpServer servidor = HttpServer.create(...)
`
Isso cria um mini servidor HTTP embutido no Java, sem precisar de Spring ou Tomcat.

**Resumo**:

Você cria um servidor HTTP porque:

1. ele permite receber requisições pela internet/local
2. transforma seu programa em uma API
3. permite criar rotas como /products
4. simula um backend real

### O que é uma rota?

Uma rota é simplesmente um caminho (endereço) dentro de uma aplicação web que responde a uma requisição.

Ela é a combinação de:

* um endereço (URL)
* um tipo de ação (GET, POST, etc.)
* e um código que executa algo quando esse endereço é acessado

Quando criamos isso em Java:



```bash 
servidor.createContext("/products", exchange -> {
    // lógica aqui
}); 
```

Estamos dizendo o seguinte:

“Quando alguém acessar /products, execute esse código”

**Como funciona na prática**

Se você acessa no navegador http://localhost:8080/products o servidor faz o seguinte:

1. Lê a URL /products
2. Procura uma rota com esse caminho
3. Executa o código associado
4. Retorna uma resposta (geralmente JSON)
