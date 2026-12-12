# Sistema de Gestão de Produção e Estoque (Padaria)

Sistema back-end desenvolvido em Java para resolver problemas reais da rotina de produção de uma padaria: controle preciso de estoque de insumos, cadastro de fichas técnicas (receitas), registro de lotes por turno e monitoramento de perdas.

## Problema que o sistema resolve
Na rotina manual de produção, é comum ocorrer falta inesperada de matéria-prima no meio de um turno, erros de proporção nas receitas e falta de visibilidade sobre o desperdício diário. Este projeto modela essas regras de negócio para garantir que nenhum lote seja produzido sem saldo suficiente e que o consumo de insumos seja rastreável.

## Status do Projeto (Em desenvolvimento)
- [x] Modelagem do domínio core em Java puro (Insumos, Unidades de Medida, Produtos e Fichas Técnicas)
- [ ] Regras de produção de lotes, cálculo de validade e fechamento de turnos
- [ ] Consultas e relatórios em memória com Stream API
- [ ] Migração para API REST com Spring Boot e banco de dados PostgreSQL
- [ ] Testes unitários com JUnit 5 e Mockito

## Tecnologias
- Java 17+ (Orientação a Objetos, Collections, Exceptions, BigDecimal)
- Git e GitHub
