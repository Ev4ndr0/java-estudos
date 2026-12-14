# java-estudos

Plano de estudos de 8 semanas em Java, Spring Boot e AWS, feito em sessões
curtas à noite. Venho de PHP/Symfony e JavaScript/Node.js/React, com
produção, integrações e troubleshooting por logs — aqui registro a
transição de stack, exercício a exercício, usando o domínio de uma loja
(o mesmo do EstoquePro, meu SaaS em produção).

## Semana 1 — Java essencial

- [ ] Segunda: orientação a objetos aplicada — `Produto` com validação,
      interface `Descontavel` (pasta `src/semana1/segunda`)
- [ ] Terça: records e enums — `Plano` com os planos reais de uma loja,
      `Venda` com itens e total (pasta `src/semana1/terca`)
- [ ] Quarta: collections — `List`, `Set`, `Map` (pasta `src/semana1/quarta`)
- [ ] Sexta: estoque em memória com `Map` (pasta `src/semana1/sexta`)

## Como rodar

Sem dependências: só o JDK 21.

```bash
javac -d out $(find src testes -name "*.java")
java -cp out testes.TestesSemana1
```

Cada exercício começa como esqueleto com `TODO` e os testes dizem o que
falta: o objetivo é fazer os testes passarem escrevendo o código, não
copiar uma solução pronta.
