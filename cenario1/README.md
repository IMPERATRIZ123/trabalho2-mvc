# Cenário 1 — Sistema de Clínica Veterinária

## Aluno
- **Nome:** Leonardo Bertuci Imperatriz
- **RA:** 1980
- **Curso:** Análise e Desenvolvimento de Sistemas — 3º Período

---

## Tabelas Identificadas

### Tabela: `tutor`
| Campo     | Tipo          | Descrição                  |
|-----------|---------------|----------------------------|
| id        | SERIAL PK     | Identificador único        |
| nome      | VARCHAR(100)  | Nome completo do tutor     |
| endereco  | VARCHAR(200)  | Endereço do tutor          |
| telefone  | VARCHAR(20)   | Telefone de contato        |

### Tabela: `animal`
| Campo    | Tipo         | Descrição                       |
|----------|--------------|---------------------------------|
| id       | SERIAL PK    | Identificador único             |
| nome     | VARCHAR(100) | Nome do animal                  |
| especie  | VARCHAR(50)  | Espécie do animal               |
| raca     | VARCHAR(50)  | Raça do animal                  |
| id_tutor | INT FK       | Referência ao tutor responsável |

### Tabela: `consulta`
| Campo   | Tipo          | Descrição                   |
|---------|---------------|-----------------------------|
| id      | SERIAL PK     | Identificador único         |
| id_animal | INT FK      | Referência ao animal        |
| data    | DATE          | Data do atendimento         |
| motivo  | VARCHAR(255)  | Motivo da consulta          |
| valor   | NUMERIC(10,2) | Valor cobrado pela consulta |

---

## Comandos SQL — CREATE TABLE

```sql
CREATE TABLE tutor (
    id       SERIAL PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    endereco VARCHAR(200) NOT NULL,
    telefone VARCHAR(20)  NOT NULL
);

CREATE TABLE animal (
    id        SERIAL PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    especie   VARCHAR(50)  NOT NULL,
    raca      VARCHAR(50)  NOT NULL,
    id_tutor  INT NOT NULL,
    CONSTRAINT fk_animal_tutor FOREIGN KEY (id_tutor) REFERENCES tutor(id)
);

CREATE TABLE consulta (
    id        SERIAL PRIMARY KEY,
    id_animal INT            NOT NULL,
    data      DATE           NOT NULL,
    motivo    VARCHAR(255)   NOT NULL,
    valor     NUMERIC(10,2)  NOT NULL,
    CONSTRAINT fk_consulta_animal FOREIGN KEY (id_animal) REFERENCES animal(id)
);
```

---

## Regras de Negócio

| # | Regra |
|---|-------|
| RN01 | Um tutor pode ter mais de um animal cadastrado (1:N entre tutor e animal). |
| RN02 | Não é permitido registrar uma consulta para um animal que não esteja cadastrado. |
| RN03 | O valor cobrado em uma consulta não pode ser negativo (valor >= 0). |
| RN04 | Cada animal pertence a exatamente um tutor (id_tutor obrigatório). |
| RN05 | É possível consultar todo o histórico de atendimentos de um animal específico. |
| RN06 | É possível listar todos os animais de um determinado tutor. |
| RN07 | Os campos nome, endereço e telefone do tutor são obrigatórios. |
| RN08 | Os campos nome, espécie e raça do animal são obrigatórios. |
| RN09 | Os campos data, motivo e valor da consulta são obrigatórios. |

---

## Fluxo da Main (simulação)

```
Tutor → Animal → Consulta
```
A consulta é o **movimento** do sistema. Ela depende de um animal, que por sua vez depende de um tutor. A Main demonstra esse encadeamento completo.
