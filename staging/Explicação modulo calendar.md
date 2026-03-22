O módulo `calendar` é, essencialmente, a camada de orquestração temporal entre `template` (planejamento) e `sprint` (execução real).

Ele existe para responder, de forma visual e consistente, a três perguntas do usuário:

- Qual sprint deveria estar acontecendo neste período? (regra da Sprint padrão)
- Qual sprint realmente aconteceu/está acontecendo? (instâncias reais)
- Como navegar no tempo entre passado, presente e próximo ciclo? (calendário)

Na prática, você descreveu um calendário com duas camadas:

1. Camada base (projeção do template padrão)  
    É uma sequência contínua de “slots de sprint” derivados da Sprint padrão do usuário.  
    Isso não precisa ser persistido como infinito; é uma projeção calculada para a janela visível (semana/mês/intervalo).  
    Ideia: “se nada mudar, o próximo ciclo será este template novamente”.
    
2. Camada superior (instâncias reais da sprint)  
    São as sprints efetivamente criadas/executadas ao longo do tempo (atual e histórico).  
    Elas “sobrescrevem visualmente” o slot base quando existem, permitindo abrir e consultar a sprint passada/atual com seus dados reais (checks, progresso, etc.).
    

---

### Papel do módulo no produto

- Centraliza a noção de linha do tempo da rotina.
- Conecta o que foi planejado no `template` com o que está sendo vivido no `sprint`.
- Permite ao usuário entender continuidade: terminou uma sprint -> próxima já está prevista pelo padrão.
- Funciona como ponto de entrada para consulta histórica e estado atual.

---

### O que ele não é (neste momento)

- Não é o local de edição profunda do template.
- Não é onde a execução diária acontece (isso é no módulo `sprint`).
- Não precisa implementar agora regras complexas de planejamento manual; basta suportar bem a Sprint padrão + overlays reais.

---

### Resumo em uma frase

O módulo `calendar` é o “mapa temporal” do sistema: projeta o futuro esperado com base no template padrão e mostra, por cima, as sprints reais que o usuário executou/está executando.