# Atividade 1 — Engenharia de Requisitos

# Estudo de Caso 1 — Conecta Campus

## 1. Concepção

O Conecta Campus pretende resolver o problema da falta de centralização dos serviços acadêmicos da universidade. Atualmente, os alunos enfrentam dificuldades para consultar informações, pois o sistema existente é lento e difícil de utilizar.

Seu principal objetivo é reunir em uma única plataforma os serviços acadêmicos, permitindo que alunos consultem notas, horários e avisos, professores publiquem materiais e comunicados e a coordenação divulgue eventos e informações acadêmicas.

## 2. Elicitação

**Principais stakeholders:**

- **Alunos:** precisam consultar notas, horários e receber avisos.
- **Professores:** precisam publicar materiais e comunicados.
- **Coordenação:** precisa divulgar eventos e informações acadêmicas.
- **Universidade:** exige segurança e acesso autenticado às informações.
- **Equipe de desenvolvimento:** responsável por desenvolver e manter o sistema.

**Técnicas de elicitação:**

1. **Entrevistas:** realizar conversas com alunos, professores e coordenadores para entender suas dificuldades, necessidades e expectativas em relação ao sistema.
2. **Questionários:** aplicar perguntas aos usuários para identificar quais funcionalidades são mais importantes e quais problemas enfrentam no sistema atual.
3. **Observação:** acompanhar como os usuários utilizam o sistema atual para identificar dificuldades e oportunidades de melhoria.

## 3. Análise e modelagem

### Requisitos funcionais (RF)

- **RF01:** O sistema deve permitir que os alunos consultem suas notas.
- **RF02:** O sistema deve permitir que os alunos consultem seus horários de aula.
- **RF03:** O sistema deve enviar avisos e comunicados aos alunos.
- **RF04:** O sistema deve permitir que os professores publiquem materiais acadêmicos.
- **RF05:** O sistema deve permitir que os professores publiquem comunicados.
- **RF06:** O sistema deve permitir que a coordenação divulgue eventos acadêmicos.

### Requisitos não funcionais (RNF)

- **RNF01:** O sistema deve exigir autenticação para acessar informações acadêmicas.
- **RNF02:** As páginas principais devem carregar em até 3 segundos em condições normais de uso.
- **RNF03:** A interface deve ser simples e permitir que os usuários encontrem as principais funcionalidades sem dificuldade.

## 4. Negociação — MoSCoW

- **Must have:** consulta de notas, consulta de horários e autenticação de usuários, pois são funcionalidades essenciais para o funcionamento do sistema.
- **Should have:** publicação de materiais e comunicados pelos professores, pois são importantes para a comunicação acadêmica.
- **Could have:** divulgação de eventos pela coordenação, pois complementa os serviços oferecidos.
- **Won't have:** chat entre alunos e professores na primeira versão, pois sua implementação pode atrasar o lançamento do sistema.

## 5. Especificação

A frase original pode ser transformada nos seguintes requisitos:

- **RNF01 — Desempenho:** o sistema deve carregar suas páginas principais em até 3 segundos em condições normais de uso.  
  **Teste:** realizar testes de desempenho e medir o tempo de carregamento das páginas.

- **RNF02 — Segurança:** o sistema deve exigir login e senha para permitir o acesso às informações acadêmicas.  
  **Teste:** tentar acessar informações acadêmicas sem realizar login e verificar se o acesso é bloqueado.

- **RNF03 — Usabilidade:** um usuário iniciante deve conseguir consultar suas notas em até 3 minutos, seguindo as instruções básicas da interface.  
  **Teste:** solicitar que usuários que nunca utilizaram o sistema realizem a consulta e medir o tempo necessário.

## 6. Validação

A equipe pode utilizar as seguintes técnicas:

1. **Prototipação:** criar modelos das telas do sistema e apresentar aos alunos, professores e coordenadores para verificar se a organização e as funcionalidades atendem às suas necessidades.
2. **Reuniões de validação:** reunir os stakeholders para revisar os requisitos, esclarecer dúvidas e confirmar se todas as necessidades importantes foram consideradas.
3. **Revisão dos requisitos:** analisar os documentos para identificar informações incompletas, contraditórias ou difíceis de compreender.

# Estudo de Caso 2 — PetCare

## 1. Elicitação e stakeholders

**Principais stakeholders:**

- **Tutores dos animais:** precisam agendar consultas pelo celular e receber lembretes de vacinação.
- **Veterinários:** precisam consultar o histórico dos animais e registrar diagnósticos, tratamentos e medicamentos.
- **Recepcionistas:** precisam controlar horários disponíveis e confirmar ou cancelar consultas.
- **Gerência:** precisa acompanhar relatórios sobre a quantidade de atendimentos.
- **Proprietário da clínica:** deseja melhorar a organização dos serviços e acompanhar os resultados do sistema.
- **Equipe de desenvolvimento:** responsável por construir e manter o PetCare.

**Técnicas de elicitação:**

1. **Entrevistas:** conversar com tutores, veterinários, recepcionistas e gerentes para compreender suas necessidades e dificuldades atuais.
2. **Observação:** acompanhar o trabalho da recepção e dos veterinários para entender como são realizados os agendamentos e registros dos animais.
3. **Questionários:** aplicar perguntas aos tutores para descobrir quais funcionalidades são mais importantes no aplicativo.

Essas técnicas permitem conhecer as necessidades dos diferentes usuários e identificar quais funcionalidades devem ser priorizadas.

## 2. Análise e especificação de requisitos

### Requisitos funcionais (RF)

- **RF01:** O sistema deve permitir que os tutores cadastrem seus animais.
- **RF02:** O sistema deve permitir que os tutores agendem consultas pelo celular.
- **RF03:** O sistema deve permitir que a recepção confirme e cancele consultas.
- **RF04:** O sistema deve permitir que os veterinários consultem o histórico dos animais.
- **RF05:** O sistema deve permitir que os veterinários registrem diagnósticos, tratamentos e medicamentos.
- **RF06:** O sistema deve enviar lembretes de vacinação aos tutores.
- **RF07:** O sistema deve permitir que a gerência visualize relatórios sobre a quantidade de atendimentos realizados.

### Requisitos não funcionais (RNF)

- **RNF01:** O sistema deve carregar suas principais telas em até 3 segundos em condições normais de uso.
- **RNF02:** O sistema deve exigir autenticação para permitir o acesso aos dados dos tutores e dos animais.
- **RNF03:** A interface deve permitir que um tutor realize o agendamento de uma consulta em até 3 minutos, após receber orientações básicas de uso.

## 3. Negociação com MoSCoW

- **Must have:** cadastro de animais, agendamento de consultas, controle de horários e acesso ao histórico dos animais. Essas funcionalidades são essenciais para organizar os atendimentos da clínica.
- **Should have:** registro de diagnósticos, tratamentos e medicamentos, além dos lembretes de vacinação. São recursos muito importantes para o acompanhamento dos animais.
- **Could have:** pagamentos pelo aplicativo e publicação de fotos dos animais. São funcionalidades interessantes, mas não são indispensáveis para o funcionamento inicial.
- **Won't have:** chat com o veterinário na primeira versão. A implementação exige mais tempo e pode aumentar a complexidade do desenvolvimento dentro do prazo de quatro meses.

A priorização considera que a primeira versão deve atender às necessidades essenciais da clínica. As demais funcionalidades poderão ser adicionadas em atualizações futuras.

## 4. Especificação de requisitos não funcionais

- **RNF01 — Desempenho:** as principais telas do sistema devem carregar em até 3 segundos em condições normais de uso.  
  **Verificação:** realizar testes de desempenho e medir o tempo de carregamento.

- **RNF02 — Segurança:** o sistema deve exigir autenticação para permitir o acesso aos dados dos tutores e dos animais.  
  **Verificação:** tentar acessar os dados sem realizar login e confirmar que o acesso seja bloqueado.

- **RNF03 — Usabilidade:** o tutor deve conseguir realizar um agendamento em até 3 minutos, após receber orientações básicas sobre o sistema.  
  **Verificação:** realizar testes com tutores e medir o tempo necessário para concluir o agendamento.

## 5. Validação dos requisitos

A equipe pode utilizar as seguintes técnicas:

1. **Prototipação:** desenvolver modelos das telas de cadastro, agendamento e consulta do histórico dos animais. Os stakeholders poderão testar os modelos e informar se atendem às suas necessidades.
2. **Reuniões de validação:** reunir tutores, veterinários, recepcionistas e gerência para revisar os requisitos e confirmar se estão corretos e completos.
3. **Revisão dos documentos:** verificar se os requisitos estão escritos de maneira clara, sem contradições e com critérios que permitam testar seu funcionamento.

Essas técnicas ajudam a identificar erros, funcionalidades esquecidas e diferenças entre o que os usuários esperam e o que a equipe pretende desenvolver.

## 6. Desafio — Priorização da primeira versão

As cinco funcionalidades escolhidas para a primeira versão do PetCare são:

### 1. Cadastro de animais

- **Necessidade atendida:** permitir que os dados dos animais sejam armazenados no sistema.
- **Beneficiados:** tutores, veterinários e recepcionistas.
- **Justificativa:** é necessário ter os dados dos animais cadastrados para organizar consultas e manter seus históricos.

### 2. Agendamento de consultas

- **Necessidade atendida:** permitir que os tutores marquem consultas pelo celular.
- **Beneficiados:** tutores e recepcionistas.
- **Justificativa:** reduz a dependência de ligações telefônicas e mensagens pelo WhatsApp, facilitando o agendamento.

### 3. Controle de horários e consultas

- **Necessidade atendida:** permitir que a recepção organize os horários disponíveis e confirme ou cancele consultas.
- **Beneficiados:** recepcionistas, veterinários e tutores.
- **Justificativa:** evita conflitos de horários e melhora a organização dos atendimentos.

### 4. Histórico dos animais

- **Necessidade atendida:** permitir que os veterinários consultem informações sobre consultas anteriores, vacinas e medicamentos.
- **Beneficiados:** veterinários e tutores.
- **Justificativa:** facilita o acompanhamento dos animais e evita a perda de informações importantes.

### 5. Registro de diagnósticos e tratamentos

- **Necessidade atendida:** permitir que os veterinários registrem diagnósticos, tratamentos e medicamentos.
- **Beneficiados:** veterinários e tutores.
- **Justificativa:** mantém as informações clínicas organizadas e atualizadas, facilitando o acompanhamento dos animais.

### Riscos de adiar as demais funcionalidades

- **Lembretes de vacinação:** os tutores precisarão acompanhar as datas de vacinação por outros meios, aumentando a possibilidade de esquecerem os prazos.
- **Relatórios de atendimentos:** a gerência terá menos facilidade para acompanhar os resultados da clínica.
- **Pagamentos pelo aplicativo:** os tutores continuarão utilizando outros meios para realizar pagamentos.
- **Chat com o veterinário:** a comunicação continuará dependendo de telefone ou WhatsApp.
- **Publicação de fotos:** os tutores não poderão compartilhar fotos dos animais dentro do sistema.

Essas funcionalidades poderão ser implementadas em versões futuras, após a entrega das ferramentas essenciais para o funcionamento da clínica.# Atividade 1 — Engenharia de Requisitos

# Estudo de Caso 1 — Conecta Campus

## 1. Concepção

O Conecta Campus pretende resolver o problema da falta de centralização dos serviços acadêmicos da universidade. Atualmente, os alunos enfrentam dificuldades para consultar informações, pois o sistema existente é lento e difícil de utilizar.

Seu principal objetivo é reunir em uma única plataforma os serviços acadêmicos, permitindo que alunos consultem notas, horários e avisos, professores publiquem materiais e comunicados e a coordenação divulgue eventos e informações acadêmicas.

## 2. Elicitação

**Principais stakeholders:**

- **Alunos:** precisam consultar notas, horários e receber avisos.
- **Professores:** precisam publicar materiais e comunicados.
- **Coordenação:** precisa divulgar eventos e informações acadêmicas.
- **Universidade:** exige segurança e acesso autenticado às informações.
- **Equipe de desenvolvimento:** responsável por desenvolver e manter o sistema.

**Técnicas de elicitação:**

1. **Entrevistas:** realizar conversas com alunos, professores e coordenadores para entender suas dificuldades, necessidades e expectativas em relação ao sistema.
2. **Questionários:** aplicar perguntas aos usuários para identificar quais funcionalidades são mais importantes e quais problemas enfrentam no sistema atual.
3. **Observação:** acompanhar como os usuários utilizam o sistema atual para identificar dificuldades e oportunidades de melhoria.

## 3. Análise e modelagem

### Requisitos funcionais (RF)

- **RF01:** O sistema deve permitir que os alunos consultem suas notas.
- **RF02:** O sistema deve permitir que os alunos consultem seus horários de aula.
- **RF03:** O sistema deve enviar avisos e comunicados aos alunos.
- **RF04:** O sistema deve permitir que os professores publiquem materiais acadêmicos.
- **RF05:** O sistema deve permitir que os professores publiquem comunicados.
- **RF06:** O sistema deve permitir que a coordenação divulgue eventos acadêmicos.

### Requisitos não funcionais (RNF)

- **RNF01:** O sistema deve exigir autenticação para acessar informações acadêmicas.
- **RNF02:** As páginas principais devem carregar em até 3 segundos em condições normais de uso.
- **RNF03:** A interface deve ser simples e permitir que os usuários encontrem as principais funcionalidades sem dificuldade.

## 4. Negociação — MoSCoW

- **Must have:** consulta de notas, consulta de horários e autenticação de usuários, pois são funcionalidades essenciais para o funcionamento do sistema.
- **Should have:** publicação de materiais e comunicados pelos professores, pois são importantes para a comunicação acadêmica.
- **Could have:** divulgação de eventos pela coordenação, pois complementa os serviços oferecidos.
- **Won't have:** chat entre alunos e professores na primeira versão, pois sua implementação pode atrasar o lançamento do sistema.

## 5. Especificação

A frase original pode ser transformada nos seguintes requisitos:

- **RNF01 — Desempenho:** o sistema deve carregar suas páginas principais em até 3 segundos em condições normais de uso.  
  **Teste:** realizar testes de desempenho e medir o tempo de carregamento das páginas.

- **RNF02 — Segurança:** o sistema deve exigir login e senha para permitir o acesso às informações acadêmicas.  
  **Teste:** tentar acessar informações acadêmicas sem realizar login e verificar se o acesso é bloqueado.

- **RNF03 — Usabilidade:** um usuário iniciante deve conseguir consultar suas notas em até 3 minutos, seguindo as instruções básicas da interface.  
  **Teste:** solicitar que usuários que nunca utilizaram o sistema realizem a consulta e medir o tempo necessário.

## 6. Validação

A equipe pode utilizar as seguintes técnicas:

1. **Prototipação:** criar modelos das telas do sistema e apresentar aos alunos, professores e coordenadores para verificar se a organização e as funcionalidades atendem às suas necessidades.
2. **Reuniões de validação:** reunir os stakeholders para revisar os requisitos, esclarecer dúvidas e confirmar se todas as necessidades importantes foram consideradas.
3. **Revisão dos requisitos:** analisar os documentos para identificar informações incompletas, contraditórias ou difíceis de compreender.

# Estudo de Caso 2 — PetCare

## 1. Elicitação e stakeholders

**Principais stakeholders:**

- **Tutores dos animais:** precisam agendar consultas pelo celular e receber lembretes de vacinação.
- **Veterinários:** precisam consultar o histórico dos animais e registrar diagnósticos, tratamentos e medicamentos.
- **Recepcionistas:** precisam controlar horários disponíveis e confirmar ou cancelar consultas.
- **Gerência:** precisa acompanhar relatórios sobre a quantidade de atendimentos.
- **Proprietário da clínica:** deseja melhorar a organização dos serviços e acompanhar os resultados do sistema.
- **Equipe de desenvolvimento:** responsável por construir e manter o PetCare.

**Técnicas de elicitação:**

1. **Entrevistas:** conversar com tutores, veterinários, recepcionistas e gerentes para compreender suas necessidades e dificuldades atuais.
2. **Observação:** acompanhar o trabalho da recepção e dos veterinários para entender como são realizados os agendamentos e registros dos animais.
3. **Questionários:** aplicar perguntas aos tutores para descobrir quais funcionalidades são mais importantes no aplicativo.

Essas técnicas permitem conhecer as necessidades dos diferentes usuários e identificar quais funcionalidades devem ser priorizadas.

## 2. Análise e especificação de requisitos

### Requisitos funcionais (RF)

- **RF01:** O sistema deve permitir que os tutores cadastrem seus animais.
- **RF02:** O sistema deve permitir que os tutores agendem consultas pelo celular.
- **RF03:** O sistema deve permitir que a recepção confirme e cancele consultas.
- **RF04:** O sistema deve permitir que os veterinários consultem o histórico dos animais.
- **RF05:** O sistema deve permitir que os veterinários registrem diagnósticos, tratamentos e medicamentos.
- **RF06:** O sistema deve enviar lembretes de vacinação aos tutores.
- **RF07:** O sistema deve permitir que a gerência visualize relatórios sobre a quantidade de atendimentos realizados.

### Requisitos não funcionais (RNF)

- **RNF01:** O sistema deve carregar suas principais telas em até 3 segundos em condições normais de uso.
- **RNF02:** O sistema deve exigir autenticação para permitir o acesso aos dados dos tutores e dos animais.
- **RNF03:** A interface deve permitir que um tutor realize o agendamento de uma consulta em até 3 minutos, após receber orientações básicas de uso.

## 3. Negociação com MoSCoW

- **Must have:** cadastro de animais, agendamento de consultas, controle de horários e acesso ao histórico dos animais. Essas funcionalidades são essenciais para organizar os atendimentos da clínica.
- **Should have:** registro de diagnósticos, tratamentos e medicamentos, além dos lembretes de vacinação. São recursos muito importantes para o acompanhamento dos animais.
- **Could have:** pagamentos pelo aplicativo e publicação de fotos dos animais. São funcionalidades interessantes, mas não são indispensáveis para o funcionamento inicial.
- **Won't have:** chat com o veterinário na primeira versão. A implementação exige mais tempo e pode aumentar a complexidade do desenvolvimento dentro do prazo de quatro meses.

A priorização considera que a primeira versão deve atender às necessidades essenciais da clínica. As demais funcionalidades poderão ser adicionadas em atualizações futuras.

## 4. Especificação de requisitos não funcionais

- **RNF01 — Desempenho:** as principais telas do sistema devem carregar em até 3 segundos em condições normais de uso.  
  **Verificação:** realizar testes de desempenho e medir o tempo de carregamento.

- **RNF02 — Segurança:** o sistema deve exigir autenticação para permitir o acesso aos dados dos tutores e dos animais.  
  **Verificação:** tentar acessar os dados sem realizar login e confirmar que o acesso seja bloqueado.

- **RNF03 — Usabilidade:** o tutor deve conseguir realizar um agendamento em até 3 minutos, após receber orientações básicas sobre o sistema.  
  **Verificação:** realizar testes com tutores e medir o tempo necessário para concluir o agendamento.

## 5. Validação dos requisitos

A equipe pode utilizar as seguintes técnicas:

1. **Prototipação:** desenvolver modelos das telas de cadastro, agendamento e consulta do histórico dos animais. Os stakeholders poderão testar os modelos e informar se atendem às suas necessidades.
2. **Reuniões de validação:** reunir tutores, veterinários, recepcionistas e gerência para revisar os requisitos e confirmar se estão corretos e completos.
3. **Revisão dos documentos:** verificar se os requisitos estão escritos de maneira clara, sem contradições e com critérios que permitam testar seu funcionamento.

Essas técnicas ajudam a identificar erros, funcionalidades esquecidas e diferenças entre o que os usuários esperam e o que a equipe pretende desenvolver.

## 6. Desafio — Priorização da primeira versão

As cinco funcionalidades escolhidas para a primeira versão do PetCare são:

### 1. Cadastro de animais

- **Necessidade atendida:** permitir que os dados dos animais sejam armazenados no sistema.
- **Beneficiados:** tutores, veterinários e recepcionistas.
- **Justificativa:** é necessário ter os dados dos animais cadastrados para organizar consultas e manter seus históricos.

### 2. Agendamento de consultas

- **Necessidade atendida:** permitir que os tutores marquem consultas pelo celular.
- **Beneficiados:** tutores e recepcionistas.
- **Justificativa:** reduz a dependência de ligações telefônicas e mensagens pelo WhatsApp, facilitando o agendamento.

### 3. Controle de horários e consultas

- **Necessidade atendida:** permitir que a recepção organize os horários disponíveis e confirme ou cancele consultas.
- **Beneficiados:** recepcionistas, veterinários e tutores.
- **Justificativa:** evita conflitos de horários e melhora a organização dos atendimentos.

### 4. Histórico dos animais

- **Necessidade atendida:** permitir que os veterinários consultem informações sobre consultas anteriores, vacinas e medicamentos.
- **Beneficiados:** veterinários e tutores.
- **Justificativa:** facilita o acompanhamento dos animais e evita a perda de informações importantes.

### 5. Registro de diagnósticos e tratamentos

- **Necessidade atendida:** permitir que os veterinários registrem diagnósticos, tratamentos e medicamentos.
- **Beneficiados:** veterinários e tutores.
- **Justificativa:** mantém as informações clínicas organizadas e atualizadas, facilitando o acompanhamento dos animais.

### Riscos de adiar as demais funcionalidades

- **Lembretes de vacinação:** os tutores precisarão acompanhar as datas de vacinação por outros meios, aumentando a possibilidade de esquecerem os prazos.
- **Relatórios de atendimentos:** a gerência terá menos facilidade para acompanhar os resultados da clínica.
- **Pagamentos pelo aplicativo:** os tutores continuarão utilizando outros meios para realizar pagamentos.
- **Chat com o veterinário:** a comunicação continuará dependendo de telefone ou WhatsApp.
- **Publicação de fotos:** os tutores não poderão compartilhar fotos dos animais dentro do sistema.

Essas funcionalidades poderão ser implementadas em versões futuras, após a entrega das ferramentas essenciais para o funcionamento da clínica.# Atividade 1 — Engenharia de Requisitos

# Estudo de Caso 1 — Conecta Campus

## 1. Concepção

O Conecta Campus pretende resolver o problema da falta de centralização dos serviços acadêmicos da universidade. Atualmente, os alunos enfrentam dificuldades para consultar informações, pois o sistema existente é lento e difícil de utilizar.

Seu principal objetivo é reunir em uma única plataforma os serviços acadêmicos, permitindo que alunos consultem notas, horários e avisos, professores publiquem materiais e comunicados e a coordenação divulgue eventos e informações acadêmicas.

## 2. Elicitação

**Principais stakeholders:**

- **Alunos:** precisam consultar notas, horários e receber avisos.
- **Professores:** precisam publicar materiais e comunicados.
- **Coordenação:** precisa divulgar eventos e informações acadêmicas.
- **Universidade:** exige segurança e acesso autenticado às informações.
- **Equipe de desenvolvimento:** responsável por desenvolver e manter o sistema.

**Técnicas de elicitação:**

1. **Entrevistas:** realizar conversas com alunos, professores e coordenadores para entender suas dificuldades, necessidades e expectativas em relação ao sistema.
2. **Questionários:** aplicar perguntas aos usuários para identificar quais funcionalidades são mais importantes e quais problemas enfrentam no sistema atual.
3. **Observação:** acompanhar como os usuários utilizam o sistema atual para identificar dificuldades e oportunidades de melhoria.

## 3. Análise e modelagem

### Requisitos funcionais (RF)

- **RF01:** O sistema deve permitir que os alunos consultem suas notas.
- **RF02:** O sistema deve permitir que os alunos consultem seus horários de aula.
- **RF03:** O sistema deve enviar avisos e comunicados aos alunos.
- **RF04:** O sistema deve permitir que os professores publiquem materiais acadêmicos.
- **RF05:** O sistema deve permitir que os professores publiquem comunicados.
- **RF06:** O sistema deve permitir que a coordenação divulgue eventos acadêmicos.

### Requisitos não funcionais (RNF)

- **RNF01:** O sistema deve exigir autenticação para acessar informações acadêmicas.
- **RNF02:** As páginas principais devem carregar em até 3 segundos em condições normais de uso.
- **RNF03:** A interface deve ser simples e permitir que os usuários encontrem as principais funcionalidades sem dificuldade.

## 4. Negociação — MoSCoW

- **Must have:** consulta de notas, consulta de horários e autenticação de usuários, pois são funcionalidades essenciais para o funcionamento do sistema.
- **Should have:** publicação de materiais e comunicados pelos professores, pois são importantes para a comunicação acadêmica.
- **Could have:** divulgação de eventos pela coordenação, pois complementa os serviços oferecidos.
- **Won't have:** chat entre alunos e professores na primeira versão, pois sua implementação pode atrasar o lançamento do sistema.

## 5. Especificação

A frase original pode ser transformada nos seguintes requisitos:

- **RNF01 — Desempenho:** o sistema deve carregar suas páginas principais em até 3 segundos em condições normais de uso.  
  **Teste:** realizar testes de desempenho e medir o tempo de carregamento das páginas.

- **RNF02 — Segurança:** o sistema deve exigir login e senha para permitir o acesso às informações acadêmicas.  
  **Teste:** tentar acessar informações acadêmicas sem realizar login e verificar se o acesso é bloqueado.

- **RNF03 — Usabilidade:** um usuário iniciante deve conseguir consultar suas notas em até 3 minutos, seguindo as instruções básicas da interface.  
  **Teste:** solicitar que usuários que nunca utilizaram o sistema realizem a consulta e medir o tempo necessário.

## 6. Validação

A equipe pode utilizar as seguintes técnicas:

1. **Prototipação:** criar modelos das telas do sistema e apresentar aos alunos, professores e coordenadores para verificar se a organização e as funcionalidades atendem às suas necessidades.
2. **Reuniões de validação:** reunir os stakeholders para revisar os requisitos, esclarecer dúvidas e confirmar se todas as necessidades importantes foram consideradas.
3. **Revisão dos requisitos:** analisar os documentos para identificar informações incompletas, contraditórias ou difíceis de compreender.

# Estudo de Caso 2 — PetCare

## 1. Elicitação e stakeholders

**Principais stakeholders:**

- **Tutores dos animais:** precisam agendar consultas pelo celular e receber lembretes de vacinação.
- **Veterinários:** precisam consultar o histórico dos animais e registrar diagnósticos, tratamentos e medicamentos.
- **Recepcionistas:** precisam controlar horários disponíveis e confirmar ou cancelar consultas.
- **Gerência:** precisa acompanhar relatórios sobre a quantidade de atendimentos.
- **Proprietário da clínica:** deseja melhorar a organização dos serviços e acompanhar os resultados do sistema.
- **Equipe de desenvolvimento:** responsável por construir e manter o PetCare.

**Técnicas de elicitação:**

1. **Entrevistas:** conversar com tutores, veterinários, recepcionistas e gerentes para compreender suas necessidades e dificuldades atuais.
2. **Observação:** acompanhar o trabalho da recepção e dos veterinários para entender como são realizados os agendamentos e registros dos animais.
3. **Questionários:** aplicar perguntas aos tutores para descobrir quais funcionalidades são mais importantes no aplicativo.

Essas técnicas permitem conhecer as necessidades dos diferentes usuários e identificar quais funcionalidades devem ser priorizadas.

## 2. Análise e especificação de requisitos

### Requisitos funcionais (RF)

- **RF01:** O sistema deve permitir que os tutores cadastrem seus animais.
- **RF02:** O sistema deve permitir que os tutores agendem consultas pelo celular.
- **RF03:** O sistema deve permitir que a recepção confirme e cancele consultas.
- **RF04:** O sistema deve permitir que os veterinários consultem o histórico dos animais.
- **RF05:** O sistema deve permitir que os veterinários registrem diagnósticos, tratamentos e medicamentos.
- **RF06:** O sistema deve enviar lembretes de vacinação aos tutores.
- **RF07:** O sistema deve permitir que a gerência visualize relatórios sobre a quantidade de atendimentos realizados.

### Requisitos não funcionais (RNF)

- **RNF01:** O sistema deve carregar suas principais telas em até 3 segundos em condições normais de uso.
- **RNF02:** O sistema deve exigir autenticação para permitir o acesso aos dados dos tutores e dos animais.
- **RNF03:** A interface deve permitir que um tutor realize o agendamento de uma consulta em até 3 minutos, após receber orientações básicas de uso.

## 3. Negociação com MoSCoW

- **Must have:** cadastro de animais, agendamento de consultas, controle de horários e acesso ao histórico dos animais. Essas funcionalidades são essenciais para organizar os atendimentos da clínica.
- **Should have:** registro de diagnósticos, tratamentos e medicamentos, além dos lembretes de vacinação. São recursos muito importantes para o acompanhamento dos animais.
- **Could have:** pagamentos pelo aplicativo e publicação de fotos dos animais. São funcionalidades interessantes, mas não são indispensáveis para o funcionamento inicial.
- **Won't have:** chat com o veterinário na primeira versão. A implementação exige mais tempo e pode aumentar a complexidade do desenvolvimento dentro do prazo de quatro meses.

A priorização considera que a primeira versão deve atender às necessidades essenciais da clínica. As demais funcionalidades poderão ser adicionadas em atualizações futuras.

## 4. Especificação de requisitos não funcionais

- **RNF01 — Desempenho:** as principais telas do sistema devem carregar em até 3 segundos em condições normais de uso.  
  **Verificação:** realizar testes de desempenho e medir o tempo de carregamento.

- **RNF02 — Segurança:** o sistema deve exigir autenticação para permitir o acesso aos dados dos tutores e dos animais.  
  **Verificação:** tentar acessar os dados sem realizar login e confirmar que o acesso seja bloqueado.

- **RNF03 — Usabilidade:** o tutor deve conseguir realizar um agendamento em até 3 minutos, após receber orientações básicas sobre o sistema.  
  **Verificação:** realizar testes com tutores e medir o tempo necessário para concluir o agendamento.

## 5. Validação dos requisitos

A equipe pode utilizar as seguintes técnicas:

1. **Prototipação:** desenvolver modelos das telas de cadastro, agendamento e consulta do histórico dos animais. Os stakeholders poderão testar os modelos e informar se atendem às suas necessidades.
2. **Reuniões de validação:** reunir tutores, veterinários, recepcionistas e gerência para revisar os requisitos e confirmar se estão corretos e completos.
3. **Revisão dos documentos:** verificar se os requisitos estão escritos de maneira clara, sem contradições e com critérios que permitam testar seu funcionamento.

Essas técnicas ajudam a identificar erros, funcionalidades esquecidas e diferenças entre o que os usuários esperam e o que a equipe pretende desenvolver.

## 6. Desafio — Priorização da primeira versão

As cinco funcionalidades escolhidas para a primeira versão do PetCare são:

### 1. Cadastro de animais

- **Necessidade atendida:** permitir que os dados dos animais sejam armazenados no sistema.
- **Beneficiados:** tutores, veterinários e recepcionistas.
- **Justificativa:** é necessário ter os dados dos animais cadastrados para organizar consultas e manter seus históricos.

### 2. Agendamento de consultas

- **Necessidade atendida:** permitir que os tutores marquem consultas pelo celular.
- **Beneficiados:** tutores e recepcionistas.
- **Justificativa:** reduz a dependência de ligações telefônicas e mensagens pelo WhatsApp, facilitando o agendamento.

### 3. Controle de horários e consultas

- **Necessidade atendida:** permitir que a recepção organize os horários disponíveis e confirme ou cancele consultas.
- **Beneficiados:** recepcionistas, veterinários e tutores.
- **Justificativa:** evita conflitos de horários e melhora a organização dos atendimentos.

### 4. Histórico dos animais

- **Necessidade atendida:** permitir que os veterinários consultem informações sobre consultas anteriores, vacinas e medicamentos.
- **Beneficiados:** veterinários e tutores.
- **Justificativa:** facilita o acompanhamento dos animais e evita a perda de informações importantes.

### 5. Registro de diagnósticos e tratamentos

- **Necessidade atendida:** permitir que os veterinários registrem diagnósticos, tratamentos e medicamentos.
- **Beneficiados:** veterinários e tutores.
- **Justificativa:** mantém as informações clínicas organizadas e atualizadas, facilitando o acompanhamento dos animais.

### Riscos de adiar as demais funcionalidades

- **Lembretes de vacinação:** os tutores precisarão acompanhar as datas de vacinação por outros meios, aumentando a possibilidade de esquecerem os prazos.
- **Relatórios de atendimentos:** a gerência terá menos facilidade para acompanhar os resultados da clínica.
- **Pagamentos pelo aplicativo:** os tutores continuarão utilizando outros meios para realizar pagamentos.
- **Chat com o veterinário:** a comunicação continuará dependendo de telefone ou WhatsApp.
- **Publicação de fotos:** os tutores não poderão compartilhar fotos dos animais dentro do sistema.

Essas funcionalidades poderão ser implementadas em versões futuras, após a entrega das ferramentas essenciais para o funcionamento da clínica.