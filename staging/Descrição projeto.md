## Visão geral do app

Seu app é um sistema de planejamento e execução de rotina em ciclos (sprints).  
A ideia central é separar claramente:

- como você planeja (Template)
- como você executa no dia a dia (Sprint)
- como isso se organiza no tempo (Calendar)

Em vez de ser só agenda ou só lista de tarefas, ele combina os dois:  
metas flexíveis + itens com horário fixo, distribuídos por dias dentro de blocos.

---

## Conceitos principais

- Template: um “molde” reutilizável de sprint (estrutura e organização).
- Sprint: uma instância real do template, usada diariamente, com progresso e check.
- Calendar: visão mensal que mostra onde cada sprint está no tempo.
- Categoria global: usuário cria categorias (emoji + nome) e reaproveita em todo o sistema.
- Sprint padrão: referência para gerar visualmente os próximos ciclos no calendário.

---

## Módulo `template` (planejamento)

É onde você desenha a sprint ideal.

### O que ele modela

- Nome/status da sprint-modelo.
- Quantidade de dias da sprint.
- Blocos (`Block`) com faixa de dias (`startDay`/`endDay`).
- Dias (`Day`) com:
    - `Goal` (meta flexível, sem horário)
    - `ScheduledGoal` (goal com horário fixo)
- Estado de interação da tela (ex.: bloco/dia selecionado, loading, erro).

### O que ele permite

- Criar, editar, duplicar, salvar templates.
- Ajustar estrutura por blocos e dias.
- Definir metas por tipo (flexível e com horário).

---

## Módulo `sprint` (execução diária)

É onde o planejamento vira prática.

### O que ele representa

- Uma sprint ativa ou histórica, criada a partir de um template.
- Estrutura “snapshot” do template no momento da criação.
- Estado real de execução por dia: check, progresso, andamento.

### Comportamento esperado

- Ao abrir a aba Sprint, o app:
    - encontra a sprint atual,
    - localiza o dia corrente dentro dela,
    - mostra os goals daquele dia para execução.
- Você marca check, acompanha avanço e consulta histórico.

---

## Módulo `calendar` (orquestração temporal mensal)

É a visão de mês que organiza todas as sprints no tempo.

### Regras que você definiu

- Não trabalha com “template” diretamente na modelagem do calendário; trabalha com sprints exibidas em slots.
- Cada sprint exibida tem status:
    - `CLOSED` (retroativa concluída)
    - `CURRENT` (sprint atual)
    - `PLANNED` (futura)

### Ponto-chave do `PLANNED`

- Pode ser oca (sem ID, só projeção visual do padrão).
- Só ganha ID quando realmente for criada/aberta.
- Também pode existir `PLANNED` registrada (com ID), quando o usuário planeja algo específico (ex.: sprint de férias).

### Escopo de tela

- A visão é mensal (`Month`).
- `Calendar` é o estado da view desse mês (seleção, loading, erro), não um agregado anual.

---

## Navegação da aplicação (3 abas)

- `Sprint`: foco no hoje (execução do dia).
- `Calendar`: foco no tempo (mês, passado/presente/futuro).
- `Templates`: foco na configuração base (modelos reutilizáveis).

---

## Essência do produto

Seu produto é um sistema cíclico de rotina:

1. você projeta um modelo ideal (Template),
2. executa uma instância real no dia a dia (Sprint),
3. acompanha continuidade e histórico no mês (Calendar).

Isso cria uma experiência consistente:  
planejamento estruturado + execução prática + visão temporal clara.