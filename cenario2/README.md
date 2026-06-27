# Cenário 2 — Sistema de Oficina Mecânica

## Aluno
- **Nome:** Leonardo Bertuci Imperatriz
- **RA:** 1980
- **Curso:** Análise e Desenvolvimento de Sistemas — 3º Período

---

## Tabelas Identificadas

### Tabela: `cliente`
| Campo    | Tipo         | Descrição               |
|----------|--------------|-------------------------|
| id       | SERIAL PK    | Identificador único     |
| nome     | VARCHAR(100) | Nome completo do cliente|
| telefone | VARCHAR(20)  | Telefone de contato     |

### Tabela: `veiculo`
| Campo      | Tipo         | Descrição                         |
|------------|--------------|-----------------------------------|
| id         | SERIAL PK    | Identificador único               |
| placa      | VARCHAR(10)  | Placa do veículo (única)          |
| modelo     | VARCHAR(100) | Modelo do veículo                 |
| ano        | INT          | Ano de fabricação                 |
| id_cliente | INT FK       | Referência ao cliente proprietário|

### Tabela: `ordem_servico`
| Campo      | Tipo          | Descrição                      |
|------------|---------------|--------------------------------|
| id         | SERIAL PK     | Identificador único            |
| id_veiculo | INT FK        | Referência ao veículo          |
| descricao  | VARCHAR(255)  | Problema relatado pelo cliente |
| valor      | NUMERIC(10,2) | Valor do serviço               |
| status     | VARCHAR(20)   | 'ABERTA' ou 'CONCLUIDA'        |

---

## Comandos SQL — CREATE TABLE

```sql
CREATE TABLE cliente (
    id       SERIAL PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    telefone VARCHAR(20)  NOT NULL
);

CREATE TABLE veiculo (
    id         SERIAL PRIMARY KEY,
    placa      VARCHAR(10)  NOT NULL UNIQUE,
    modelo     VARCHAR(100) NOT NULL,
    ano        INT          NOT NULL,
    id_cliente INT          NOT NULL,
    CONSTRAINT fk_veiculo_cliente FOREIGN KEY (id_cliente) REFERENCES cliente(id)
);

CREATE TABLE ordem_servico (
    id         SERIAL PRIMARY KEY,
    id_veiculo INT            NOT NULL,
    descricao  VARCHAR(255)   NOT NULL,
    valor      NUMERIC(10,2)  NOT NULL,
    status     VARCHAR(20)    NOT NULL DEFAULT 'ABERTA',
    CONSTRAINT fk_os_veiculo FOREIGN KEY (id_veiculo) REFERENCES veiculo(id)
);
```

---

## Regras de Negócio

| # | Regra |
|---|-------|
| RN01 | Um cliente pode ter mais de um veículo cadastrado (1:N entre cliente e veículo). |
| RN02 | Não é permitido abrir uma ordem de serviço para um veículo que não esteja cadastrado. |
| RN03 | O valor do serviço não pode ser negativo (valor >= 0). |
| RN04 | A ordem de serviço deve indicar se está **ABERTA** ou **CONCLUIDA**. |
| RN05 | É possível consultar todo o histórico de manutenções de um veículo específico. |
| RN06 | Cada veículo pertence a exatamente um cliente (id_cliente obrigatório). |
| RN07 | A placa do veículo deve ser única no sistema. |
| RN08 | Os campos nome e telefone do cliente são obrigatórios. |

---

## Fluxo da Main (simulação)

```
Cliente → Veículo → Ordem de Serviço
```
A ordem de serviço é o **movimento** do sistema. Ela depende de um veículo, que por sua vez depende de um cliente.
