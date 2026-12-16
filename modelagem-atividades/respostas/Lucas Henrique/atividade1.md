# Atividade 1 — Engenharia de Requisitos

**Aluno:** _[Lucas Henrique Silva Cruz]_
**Disciplina:** _[Modelagem de sistemas]_
**Data:** _[30/10]_

---

# Estudo de Caso 1 — Conecta Campus

## 1. Concepção

_O sistema tem como objetivo principal centralizar os serviços acadêmicos, facilitando a consulta e o trabalho para ambos os professores e os alunos._

---

## 2. Elicitação

### 2.1 Principais stakeholders

| Stakeholder | Interesse / Necessidade |
|-------------|-------------------------|
| _[Alunos]_ | _[Consultar e resolver demandas acadêmicas, receber avisos, consultar horário de aula]_ |
| _[Professores]_ | _[Publicação de atividades e comunicados, além de poder se comunicar com os alunos]_ |
| _[Coordenação]_ | _[Divulgar eventos e informações acadêmicas]_ |
| _[Universidade]_ | _[Unicidade de usuários utilizando o sistema]_ |

### 2.2 Técnicas de elicitação

**Técnica 1: _[Entrevistas]_**

- **Como seria aplicada:** _[a equipe realizaria entrevistas semiestruturadas com representantes de alunos, professores e coordenação, usando perguntas abertas sobre as dificuldades do sistema atual e as funcionalidades desejadas.]_
- **Com quem:** _[alunos, professores e coordenação]_

**Técnica 2: _[Questionários]_**

- **Como seria aplicada:** _[seria enviado um formulário online aos alunos para medir, em escala de 1 a 5, a importância de funcionalidades como consulta de notas, horários e avisos, além de coletar queixas sobre lentidão e usabilidade]_
- **Com quem:** _[Todos os stakeholders]_

---

## 3. Análise e modelagem

### 3.1 Requisitos funcionais

| ID | Descrição |
|----|-----------|
| RF01 | _[O sistema deve permitir o cadastramento dos envolvidos]_ |
| RF02 | _[O sistema deve dá acesso a consulta de atividades ou notas para os alunos]_ |
| RF03 | _[O sistema deve permitir que os professores publiquem atividades ou avisos aos alunos]_ |
| RF04 | _[O sistema deve permitir a gestão a comunicação de eventos ou avisos gerais]_ |
| RF05 | _[O sistema deve disponibilizar um chat para alunos e professores]_ |

### 3.2 Requisitos não funcionais

| ID | Descrição |
|----|-----------|-----------|
| RNF01 | _[O sistema deve ser otimizado]_ |
| RNF02 | _[O sistema deve ter uma interface intuitiva e de fácil navegação]_ |
| RNF03 | _[O sistema deve ser exclusivo apenas para os envolvidos]_ |

---

## 4. Negociação (MoSCoW)

| Requisito / Funcionalidade | Classificação | Justificativa |
|---------------|----------------------------|---------------|
| _[RF01]_ | _[Must]_ | _[É de suma importância que o sistema deva ter um sistema de cadastramento para a identificação dos envolvidos]_ |
| _[RF02]_ | _[Must]_ | _[Objetivo principal do sistema]_ |
| _[RF03]_ | _[Must]_ | _[Objetivo principal do sistema]_ |
| _[RF04]_ | _[Should]_ | _[Importante, mas dá para viver sem avisos de eventos ou acadêmicos]_ |
| _[RF05]_ | _[Could]_ | _[Interessante, mas não necessário para o sistema]_ |

---
## 5. Especificação

Frase original: *"O aplicativo deve ser rápido, seguro e fácil de usar."*

| ID | Requisito mensurável | Critério objetivo | Como testar |
|----|----------------------|-------------------|-------------|
| RNF01 (Desempenho) | O sistema deve exibir notas e horários rapidamente, mesmo com muitos acessos simultâneos. | Tempo de resposta de até 3 segundos em 95% das requisições, com até 1.000 usuários simultâneos. | Teste de carga com ferramentas como JMeter ou k6, simulando 1.000 acessos simultâneos e medindo o tempo de resposta. |
| RNF02 (Segurança) | O sistema deve permitir acesso às informações acadêmicas apenas a usuários autenticados. | 100% das páginas acadêmicas bloqueadas sem login; senhas armazenadas com hash; sessão expira após 15 minutos de inatividade. | Testes automatizados tentando acessar as rotas sem autenticação (resultado esperado: acesso negado), e verificação do banco de dados e do tempo de sessão. |
| RNF03 (Usabilidade) | O sistema deve ser fácil de usar por alunos e professores, sem necessidade de treinamento. | 90% dos usuários conseguem consultar suas notas em até 1 minuto e em no máximo 3 cliques; pontuação SUS ≥ 70. | Teste de usabilidade com pelo menos 10 usuários reais, cronometrando a tarefa e aplicando o questionário SUS ao final. |

---

## 6. Validação

**Técnica 1: _[Prototipação]_**

- **Como seria aplicada:** _[A equipe criaria protótipos de telas (ex.: consulta de notas, publicação de avisos) e os apresentaria aos stakeholders para que testem e deem feedback antes do desenvolvimento.]_
- **Participantes:** _[Alunos, professores e coordenação.]_
- **O que ajuda a identificar:** _[Requisitos mal compreendidos, funcionalidades faltantes e problemas de usabilidade logo no início, quando corrigir é mais barato.]_

**Técnica 2: _[Revisão dos requisitos com os stakeholders (inspeção/walkthrough)]_**

- **Como seria aplicada:** _[A equipe realizaria uma reunião para apresentar o documento de requisitos e revisar item por item, usando um checklist (o requisito está claro? é verificável? há conflito com outro?).]_
- **Participantes:** _[Representantes dos alunos, professores, coordenação e equipe de TI da universidade.]_
- **O que ajuda a identificar:** _[Ambiguidades, contradições, omissões e divergências entre o que foi pedido e o que foi especificado.]_

---
---

# Estudo de Caso 2 — PetCare

## 1. Elicitação e stakeholders

### 1.1 Stakeholders e necessidades

| Stakeholder | Necessidades |
|-------------|--------------|
| Tutores dos animais | Marcar consultas pelo celular e receber lembretes de vacinação. |
| Veterinários | Consultar o histórico do animal e registrar diagnósticos, tratamentos e medicamentos. |
| Recepção | Controlar os horários disponíveis e confirmar ou cancelar consultas. |
| Gerência | Visualizar relatórios sobre a quantidade de atendimentos realizados. |
| Proprietário da clínica | Sistema rápido, seguro e fácil de usar, entregue em quatro meses e dentro do orçamento. |

### 1.2 Técnicas de elicitação

**Técnica 1: _[Observação]_**

- **Como seria aplicada:** _[A equipe acompanharia a rotina da recepção e dos veterinários, vendo como os agendamentos por telefone e WhatsApp são feitos e como as fichas e arquivos são consultados.]_
- **Justificativa da escolha:** _[O processo atual é manual e disperso. Observar o trabalho real revela gargalos e etapas que os funcionários não percebem ou não sabem explicar.]_

**Técnica 2: _[Entrevistas]_**

- **Como seria aplicada:** _[Entrevistas semiestruturadas com tutores, veterinários, recepção, gerência e proprietário, usando perguntas abertas sobre dificuldades atuais e funcionalidades desejadas.]_
- **Justificativa da escolha:** _[Cada grupo tem necessidades diferentes. As entrevistas permitem aprofundar cada ponto e esclarecer dúvidas, além de entender as prioridades do proprietário.]_

---

## 2. Análise e especificação de requisitos

### 2.1 Requisitos funcionais

| ID | Descrição | Stakeholder |
|----|-----------|-------------|
| RF01 | O sistema deve permitir que o tutor agende consultas pelo celular, escolhendo entre os horários disponíveis. | Tutores |
| RF02 | O sistema deve enviar lembretes de vacinação ao tutor antes da data prevista. | Tutores |
| RF03 | O sistema deve permitir que o veterinário consulte o histórico completo do animal (consultas, vacinas e medicamentos). | Veterinários |
| RF04 | O sistema deve permitir que o veterinário registre diagnósticos, tratamentos e medicamentos de cada atendimento. | Veterinários |
| RF05 | O sistema deve permitir que a recepção visualize os horários disponíveis e confirme ou cancele consultas. | Recepção |
| RF06 | O sistema deve gerar relatórios com a quantidade de atendimentos realizados por período. | Gerência |

### 2.2 Requisitos não funcionais

| ID | Categoria | Descrição verificável |
|----|-----------|-----------------------|
| RNF01 | Desempenho | O histórico do animal deve ser carregado em até 2 segundos em 95% das consultas. |
| RNF02 | Segurança | Os dados dos animais e tutores devem ser acessados apenas por usuários autenticados, com perfis de permissão por função (tutor, veterinário, recepção, gerência) e comunicação via HTTPS. |
| RNF03 | Usabilidade | Um tutor sem treinamento deve conseguir agendar uma consulta em até 2 minutos e em no máximo 5 passos. |

---

## 3. Negociação com MoSCoW

| Classificação | Funcionalidade | Justificativa |
|---------------|----------------|---------------|
| **Must have** | Agendamento de consultas pelo app (RF01) | Substitui o telefone e o WhatsApp, principal dor do negócio. |
| **Must have** | Histórico do animal (RF03) | Resolve o problema das fichas e arquivos separados. |
| **Must have** | Registro de diagnósticos, tratamentos e medicamentos (RF04) | Alimenta o histórico, sem o qual ele não tem utilidade. |
| **Must have** | Controle de horários e confirmação/cancelamento pela recepção (RF05) | Necessário para o agendamento funcionar na prática. |
| **Should have** | Lembretes de vacinação (RF02) | Muito valioso para o tutor e para a clínica, mas o sistema funciona sem ele na primeira entrega. |
| **Should have** | Relatórios de atendimentos (RF06) | Importante para a gerência, mas não impede a operação diária. |
| **Could have** | Publicação de fotos dos animais | Desejável e de baixo valor clínico. Entra se sobrar tempo e orçamento. |
| **Won't have** | Pagamento pelo aplicativo | Exige integração com meios de pagamento e segurança extra, o que é arriscado para quatro meses. |
| **Won't have** | Chat com o veterinário | Alta complexidade (tempo real, moderação) e o contato por WhatsApp já existe. |

### 3.1 Justificativas específicas

**Pagamento pelo aplicativo:**

_[Won't have. Exige integração com gateways de pagamento, requisitos rigorosos de segurança e tratamento de dados financeiros. Isso consumiria grande parte dos quatro meses e do orçamento, e a clínica já recebe pagamentos por outros meios. Pode ser planejado para uma versão futura.]_

**Chat com o veterinário:**

_[Won't have. Exige mensagens em tempo real, notificações e definição de regras (horário de atendimento, responsabilidade). O WhatsApp já cobre essa necessidade provisoriamente, então o chat pode ficar para uma versão posterior.]_

**Publicação de fotos dos animais:**

_[Could have. É uma funcionalidade de engajamento, sem impacto no atendimento clínico. Só deve ser implementada se houver tempo e orçamento após concluir as funcionalidades Must e Should.]_

---

## 4. Especificação de requisitos não funcionais

Frase original: *"O sistema deve ser rápido, seguro e muito fácil de usar."*

| ID | Atributo | Requisito mensurável | Critério objetivo | Forma de verificação |
|----|----------|----------------------|-------------------|----------------------|
| RNF01 | Desempenho | O sistema deve responder rapidamente às ações dos usuários. | Páginas e consultas carregam em até 2 segundos em 95% das requisições, com até 200 usuários simultâneos. | Teste de carga (JMeter ou k6) medindo o tempo de resposta. |
| RNF02 | Segurança | O sistema deve proteger os dados de tutores e animais. | Senhas armazenadas com hash; tráfego via HTTPS (TLS 1.2+); 100% das rotas protegidas por autenticação; cada perfil acessa apenas seus dados. | Testes automatizados de acesso sem login e com perfil indevido, além de análise de vulnerabilidades (ex.: OWASP ZAP). |
| RNF03 | Usabilidade | O sistema deve ser de fácil utilização por pessoas sem treinamento. | 90% dos tutores agendam uma consulta em até 2 minutos, sem ajuda; pontuação SUS ≥ 75. | Teste de usabilidade com pelo menos 10 usuários reais, cronometrando a tarefa e aplicando o questionário SUS. |

---

## 5. Validação dos requisitos

**Técnica 1: _[Prototipação]_**

- **Como seria aplicada:** _[Seriam criados protótipos das telas principais (agendamento, histórico, agenda da recepção) e apresentados a tutores, veterinários e recepção para que simulem o uso e deem feedback.]_
- **Como ajuda a identificar erros, omissões ou divergências:** _[O usuário vê e testa a solução antes de ela ser construída, o que revela funcionalidades esquecidas, fluxos confusos e expectativas diferentes do que foi especificado.]_

**Técnica 2: _[Revisão formal dos requisitos com os stakeholders]_**

- **Como seria aplicada:** _[Uma reunião com o proprietário, a gerência, a recepção e os veterinários para revisar a lista de requisitos item por item, com um checklist (clareza, verificabilidade, ausência de conflitos, aderência à necessidade).]_
- **Como ajuda a identificar erros, omissões ou divergências:** _[Permite confirmar se cada requisito representa o que o stakeholder pediu, encontrar requisitos ambíguos ou contraditórios e alinhar o escopo ao prazo de quatro meses.]_

---

## 6. Desafio — Priorização da primeira versão

### Funcionalidade 1: _[Agendamento de consultas pelo celular]_

- **Necessidade que atende:** _[Marcar consultas sem depender de telefone ou WhatsApp.]_
- **Quem será beneficiado:** _[Tutores e recepção, que reduz o trabalho manual de agendamento.]_
- **Por que deve estar na primeira versão:** _[É o principal problema atual da clínica e a base para as demais funcionalidades.]_

### Funcionalidade 2: _[Gestão da agenda pela recepção (confirmar/cancelar e controlar horários)]_

- **Necessidade que atende:** _[Controlar horários disponíveis e organizar os atendimentos.]_
- **Quem será beneficiado:** _[Recepção e tutores.]_
- **Por que deve estar na primeira versão:** _[Sem ela, os agendamentos feitos pelo app não podem ser organizados nem confirmados.]_

### Funcionalidade 3: _[Histórico clínico do animal]_

- **Necessidade que atende:** _[Encontrar rapidamente consultas, vacinas e medicamentos anteriores, hoje espalhados em fichas.]_
- **Quem será beneficiado:** _[Veterinários e tutores.]_
- **Por que deve estar na primeira versão:** _[Resolve a dor de informações dispersas e melhora a qualidade do atendimento.]_

### Funcionalidade 4: _[Registro de diagnósticos, tratamentos e medicamentos]_

- **Necessidade que atende:** _[Registrar digitalmente cada atendimento.]_
- **Quem será beneficiado:** _[Veterinários.]_
- **Por que deve estar na primeira versão:** _[É o que alimenta o histórico clínico, então as duas funcionalidades precisam andar juntas.]_

### Funcionalidade 5: _[Lembretes de vacinação]_

- **Necessidade que atende:** _[Evitar que o tutor esqueça as vacinas dos animais.]_
- **Quem será beneficiado:** _[Tutores e a clínica (mais retorno de clientes e melhor saúde dos animais).]_
- **Por que deve estar na primeira versão:** _[Tem alto valor para o tutor e custo de implementação relativamente baixo, já que usa dados do histórico.]_

### Riscos de adiar as demais funcionalidades

| Funcionalidade adiada | Risco | Possível mitigação |
|-----------------------|-------|--------------------|
| Relatórios de atendimentos | A gerência continuará sem visão consolidada dos atendimentos. | Exportar os dados em planilha manualmente até a versão 2. |
| Pagamento pelo aplicativo | O tutor precisará pagar presencialmente, sem a conveniência esperada. | Manter os meios de pagamento atuais e planejar a integração na versão 2. |
| Chat com o veterinário | Dúvidas continuarão sendo resolvidas por WhatsApp, fora do sistema e sem registro. | Manter o WhatsApp e avaliar o chat em uma versão futura. |
| Publicação de fotos | Menor engajamento dos tutores. | Baixo impacto, pode ser incluída depois sem prejudicar a operação. |