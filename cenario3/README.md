# Cenário 3 — Sistema de Escola de Cursos Livres

## Aluno
- **Nome:** Leonardo Bertuci Imperatriz
- **RA:** 1980
- **Curso:** Análise e Desenvolvimento de Sistemas — 3º Período

---

## Tabelas Identificadas

### Tabela: `aluno`
| Campo    | Tipo         | Descrição               |
|----------|--------------|-------------------------|
| id       | SERIAL PK    | Identificador único     |
| nome     | VARCHAR(100) | Nome completo do aluno  |
| email    | VARCHAR(150) | E-mail único do aluno   |
| telefone | VARCHAR(20)  | Telefone de contato     |

### Tabela: `curso`
| Campo              | Tipo         | Descrição                        |
|--------------------|--------------|----------------------------------|
| id                 | SERIAL PK    | Identificador único              |
| nome               | VARCHAR(100) | Nome do curso                    |
| descricao          | VARCHAR(255) | Descrição do conteúdo            |
| carga_horaria      | INT          | Carga horária total (horas)      |
| vagas_totais       | INT          | Total de vagas disponíveis       |
| vagas_disponiveis  | INT          | Vagas ainda não preenchidas      |

### Tabela: `matricula`
| Campo           | Tipo          | Descrição                    |
|-----------------|---------------|------------------------------|
| id              | SERIAL PK     | Identificador único          |
| id_aluno        | INT FK        | Referência ao aluno          |
| id_curso        | INT FK        | Referência ao curso          |
| data_matricula  | DATE          | Data em que foi matriculado  |
| valor           | NUMERIC(10,2) | Valor pago na matrícula      |

---

## Comandos SQL — CREATE TABLE

```sql
CREATE TABLE aluno (
    id       SERIAL PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    email    VARCHAR(150) NOT NULL UNIQUE,
    telefone VARCHAR(20)  NOT NULL
);

CREATE TABLE curso (
    id                 SERIAL PRIMARY KEY,
    nome               VARCHAR(100) NOT NULL,
    descricao          VARCHAR(255) NOT NULL,
    carga_horaria      INT NOT NULL,
    vagas_totais       INT NOT NULL,
    vagas_disponiveis  INT NOT NULL
);

CREATE TABLE matricula (
    id              SERIAL PRIMARY KEY,
    id_aluno        INT            NOT NULL,
    id_curso        INT            NOT NULL,
    data_matricula  DATE           NOT NULL,
    valor           NUMERIC(10,2)  NOT NULL,
    CONSTRAINT fk_matricula_aluno FOREIGN KEY (id_aluno) REFERENCES aluno(id),
    CONSTRAINT fk_matricula_curso FOREIGN KEY (id_curso) REFERENCES curso(id),
    CONSTRAINT uq_aluno_curso UNIQUE (id_aluno, id_curso)
);
```

---

## Regras de Negócio

| # | Regra |
|---|-------|
| RN01 | Não é permitido matricular um aluno em um curso que já atingiu o limite de vagas. |
| RN02 | Um mesmo aluno não pode ser matriculado duas vezes no mesmo curso. |
| RN03 | Não é possível matricular um aluno que não esteja cadastrado. |
| RN04 | Não é possível matricular em um curso que não esteja cadastrado. |
| RN05 | O valor pago na matrícula não pode ser negativo (valor >= 0). |
| RN06 | Ao registrar uma matrícula, o campo `vagas_disponiveis` do curso deve ser decrementado em 1. |
| RN07 | É possível consultar todos os alunos matriculados em um curso. |
| RN08 | É possível consultar todos os cursos em que um aluno está matriculado. |
| RN09 | Os campos nome, email e telefone do aluno são obrigatórios. |
| RN10 | O e-mail do aluno deve ser único no sistema. |

---

## Fluxo da Main (simulação)

```
Aluno → Curso → Matrícula
```
A matrícula é o **movimento** do sistema. Ela conecta um aluno a um curso e só pode existir se ambos já estiverem cadastrados. A Main também demonstra as tentativas de matrícula inválida (sem vaga e duplicada).
