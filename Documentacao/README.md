# Introdução

Informações básicas do projeto.

* **Projeto:** ReFood
* **Repositório GitHub:** [\[LINK PARA O REPOSITÓRIO NO GITHUB\]][(https://github.com/ICEI-PUC-Minas-PMGCC-TI/ti1-g9-vicio-em-internet)]
* **Membros da equipe:**

  -[Ana Flávia Menezes de Almeida](https://github.com/Ana-hub2000)
  -[Clarisse de Assis Pereira](https://github.com/ClarissedeAssis)
  -[Gabrielly Neres Barbará](https://github.com/gabriellyneresb)
  -[Vinicius Cristiano Pinto Lages de Silveira](https://github.com/viniilages)


![alt text](image.png)

# Contexto

## Problema
 O desperdício de alimentos é um problema cada vez mais recorrente na sociedade atual. Restaurantes, lanchonetes e estabelecimentos alimentícios frequentemente descartam refeições e produtos ainda próprios para consumo devido à baixa demanda em determinados horários, proximidade da validade ou excesso de produção. Enquanto isso, muitas pessoas enfrentam dificuldades para encontrar refeições de qualidade com preços acessíveis.

Além do impacto social, o desperdício de comida também gera consequências ambientais significativas, como o aumento da produção de resíduos e o uso desnecessário de recursos naturais envolvidos na produção dos alimentos. Esse cenário vai diretamente contra os princípios defendidos pelos Objetivos de Desenvolvimento Sustentável (ODS), especialmente aqueles relacionados ao consumo responsável e à redução da fome.

Outro fator importante é a dificuldade de conexão entre consumidores interessados em refeições mais baratas e estabelecimentos que desejam evitar prejuízos com alimentos não vendidos. Muitas vezes, a comida é descartada simplesmente pela ausência de uma plataforma prática que facilite essa comunicação de forma rápida e acessível.
## Objetivos
A aplicação tem como objetivo conectar consumidores e estabelecimentos alimentícios através de uma plataforma semelhante a aplicativos de delivery, porém sem a realização de entregas. O ReFood permitirá que restaurantes, padarias, mercados e lanchonetes disponibilizem refeições e produtos com preços reduzidos para retirada no local, evitando desperdícios e tornando a alimentação mais acessível.

O aplicativo busca incentivar práticas alinhadas às ODS, estimulando o melhor aproveitamento dos alimentos e reduzindo desperdícios. Além disso, disponibilizará ferramentas que facilitem a divulgação de ofertas e aproximem consumidores de estabelecimentos que desejam evitar perdas com produtos não vendidos.

Os principais enfoques da solução serão:
* Redução do desperdício de alimentos
* Oferta de comida de qualidade por preços acessíveis
* Incentivo ao consumo consciente
* Divulgação de ofertas em tempo real
* Aproximação entre consumidores e estabelecimentos
* Contribuição para práticas sustentáveis alinhadas às ODS

## Justificativa

 Nos últimos anos, o desperdício de alimentos tornou-se um problema cada vez mais debatido devido aos impactos ambientais, sociais e econômicos causados pelo descarte excessivo de comida. Grande parte dos alimentos jogados fora diariamente ainda está própria para consumo, mas acaba sendo descartada por fatores como baixa demanda, excesso de produção ou proximidade da validade.
	Durante entrevistas realizadas com possíveis usuários e comerciantes, foi possível observar o interesse em alternativas que permitam reduzir essas perdas de forma prática e acessível. Consumidores demonstraram interesse em adquirir refeições e produtos de qualidade por preços reduzidos, enquanto estabelecimentos buscam maneiras de diminuir prejuízos causados por itens não vendidos.  

Nesse contexto, o **ReFood** surge como uma solução capaz de conectar consumidores e estabelecimentos alimentícios, permitindo o melhor aproveitamento dos alimentos e incentivando práticas alinhadas às ODS. Além de beneficiar os comerciantes na redução de perdas, a plataforma também amplia o acesso da população a refeições de qualidade com preços mais acessíveis.
 ## Público alvo
O desenvolvimento da solução tem como público-alvo principal pessoas interessadas em adquirir refeições e alimentos de qualidade por preços mais acessíveis. Isso inclui estudantes, trabalhadores, famílias e qualquer usuário que deseje economizar na alimentação sem abrir mão da qualidade dos produtos consumidos.

Na outra ponta, contamos com restaurantes, padarias, mercados, cafeterias e lanchonetes que buscam alternativas para reduzir desperdícios e minimizar prejuízos causados por produtos não vendidos. Esses estabelecimentos poderão utilizar a plataforma para divulgar ofertas de maneira prática e alcançar consumidores interessados em aproveitar essas oportunidades.  

Dessa forma, o **ReFood** beneficia tanto consumidores quanto comerciantes, promovendo uma relação de consumo mais consciente e alinhada às propostas das ODS relacionadas ao consumo e produção responsáveis.


## Histórias de Usuários

| EU COMO... (Persona)    | QUERO/PRECISO... (Funcionalidade)                             | PARA... (Motivo/Valor)                                                 |
| ----------------------- | ------------------------------------------------------------- | ---------------------------------------------------------------------- |
| Consumidor              | Visualizar ofertas de alimentos próximas da minha localização | Encontrar refeições de qualidade com preços mais acessíveis            |
| Consumidor              | Reservar produtos disponíveis no aplicativo                   | Garantir que o alimento desejado não seja descartado antes da retirada |
| Consumidor              | Filtrar ofertas por categoria ou fornecedor                   | Encontrar opções que atendam melhor às minhas preferências             |
| Consumidor              | Receber notificações de novas promoções                       | Aproveitar ofertas antes que elas se esgotem                           |
| Fornecedor parceiro     | Cadastrar produtos e refeições excedentes                     | Reduzir perdas causadas por alimentos não vendidos                     |
| Fornecedor parceiro     | Atualizar ofertas em tempo real                               | Informar os consumidores sobre a disponibilidade dos produtos          |
| Fornecedor parceiro     | Acompanhar relatórios de vendas e desperdício evitado         | Avaliar os resultados obtidos com o uso da plataforma                  |
| Consumidor e fornecedor | Avaliar experiências após a retirada                          | Melhorar a confiança e a qualidade do serviço oferecido                |
## Casos de Uso — ReFood

A seguir estão descritos os casos de uso detalhados da plataforma ReFood, organizados por ator.

---

### Atores

| Ator            | Descrição                                                                          |
| --------------- | ---------------------------------------------------------------------------------- |
| Usuário         | Cliente da plataforma que busca e reserva ofertas de alimentos.                    |
| Estabelecimento | Empresa parceira que cadastra produtos e disponibiliza ofertas.                    |
| Sistema         | Responsável por ações automáticas como validações, cálculos e redirecionamentos.  |

---

## UC-001 — Cadastrar Usuário

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-001                                                                    |
| **Nome**               | Cadastrar Usuário                                                         |
| **Sumário**            | Permite que um novo cliente crie uma conta na plataforma ReFood.          |
| **Atores**             | Usuário                                                                   |
| **Pré-condições**      | O usuário não possui conta cadastrada na plataforma.                      |
| **Descrição Detalhada** | 1. O usuário acessa a tela de cadastro. <br> 2. Preenche nome, e-mail, senha, telefone e endereço. <br> 3. Opcionalmente, seleciona uma foto de perfil. <br> 4. O sistema exibe preview da foto selecionada. <br> 5. O usuário confirma o cadastro. <br> 6. O sistema envia os dados à API via POST. <br> 7. O sistema exibe mensagem de sucesso. <br> 8. O usuário é redirecionado para a tela de login. |
| **Pós-condições**      | Conta criada com sucesso. Usuário redirecionado à tela de login.          |
| **Exceções / Cursos Alternativos** | 3a. O usuário não adiciona foto — o sistema utiliza avatar padrão. <br> 6a. E-mail já cadastrado — a API retorna erro e o sistema exibe mensagem informativa. <br> 6b. Falha de conexão — o sistema exibe mensagem de erro de servidor. |
| **Interface**          | Tela de cadastro de usuário com campos de texto, upload de foto e botão de confirmação. |
| **Requisitos Não Funcionais** | RF-N01 — Os dados devem ser enviados via HTTPS. <br> RF-N02 — O sistema deve responder em até 3 segundos. |
| **Use Cases Relacionados** | <<include>> UC-002 (Fazer Login) |

---

## UC-002 — Fazer Login (Usuário)

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-002                                                                    |
| **Nome**               | Fazer Login (Usuário)                                                     |
| **Sumário**            | Permite que o usuário autentique-se na plataforma com e-mail e senha.    |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário possui conta cadastrada na plataforma.                          |
| **Descrição Detalhada** | 1. O usuário acessa a tela de login. <br> 2. Informa e-mail e senha. <br> 3. O sistema envia as credenciais à API via POST. <br> 4. A API valida as credenciais e retorna os dados do usuário. <br> 5. O sistema salva a sessão no localStorage. <br> 6. O usuário é redirecionado para a tela de ofertas. |
| **Pós-condições**      | Usuário autenticado com sessão ativa no localStorage.                    |
| **Exceções / Cursos Alternativos** | 3a. Credenciais inválidas — a API retorna erro e o sistema exibe mensagem de erro. <br> 3b. Falha de conexão — o sistema exibe mensagem de erro de servidor. |
| **Interface**          | Tela de login com campos de e-mail, senha e botão de entrar.             |
| **Requisitos Não Funcionais** | RF-N01 — A senha não deve ser exibida em texto puro na interface. <br> RF-N02 — O sistema deve responder em até 3 segundos. |
| **Use Cases Relacionados** | <<extend>> UC-004 (Editar Perfil) <br> <<extend>> UC-009 (Visualizar Ofertas) |

---

## UC-003 — Fazer Logout (Usuário)

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-003                                                                    |
| **Nome**               | Fazer Logout (Usuário)                                                    |
| **Sumário**            | Permite que o usuário encerre sua sessão na plataforma.                  |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário está autenticado com sessão ativa.                             |
| **Descrição Detalhada** | 1. O usuário aciona a opção de logout. <br> 2. O sistema remove os dados de sessão do localStorage. <br> 3. O usuário é redirecionado para a tela de login. |
| **Pós-condições**      | Sessão encerrada e dados removidos do localStorage.                      |
| **Exceções / Cursos Alternativos** | — |
| **Interface**          | Botão de logout disponível no perfil ou menu de navegação.               |
| **Requisitos Não Funcionais** | RF-N03 — Após logout, o acesso às telas protegidas deve ser bloqueado. |
| **Use Cases Relacionados** | <<include>> UC-002 (Fazer Login) |

---

## UC-004 — Editar Perfil (Usuário)

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-004                                                                    |
| **Nome**               | Editar Perfil (Usuário)                                                   |
| **Sumário**            | Permite que o usuário atualize seus dados cadastrais e foto de perfil.   |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário está autenticado.                                               |
| **Descrição Detalhada** | 1. O usuário acessa a tela de edição de perfil. <br> 2. O sistema preenche os campos com os dados atuais. <br> 3. O usuário altera os campos desejados (nome, e-mail, senha, telefone, endereço). <br> 4. Opcionalmente, seleciona uma nova foto. <br> 5. O sistema exibe preview da nova foto. <br> 6. O usuário confirma as alterações. <br> 7. O sistema envia os dados à API via PUT. <br> 8. O sistema atualiza os dados no localStorage. <br> 9. O usuário é redirecionado para a tela de perfil. |
| **Pós-condições**      | Dados do usuário atualizados na base e no localStorage.                  |
| **Exceções / Cursos Alternativos** | 7a. Erro na API — o sistema exibe mensagem de erro e permanece na tela. <br> 7b. Falha de conexão — o sistema exibe mensagem de erro de servidor. |
| **Interface**          | Tela de edição com campos pré-preenchidos, área de upload de foto com preview e botão de salvar. |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N04 — Fotos devem ser salvas no servidor e referenciadas por nome de arquivo. |
| **Use Cases Relacionados** | <<include>> UC-002 (Fazer Login) |

---

## UC-005 — Cadastrar Estabelecimento

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-005                                                                    |
| **Nome**               | Cadastrar Estabelecimento                                                 |
| **Sumário**            | Permite que um estabelecimento crie uma conta na plataforma em duas etapas. |
| **Atores**             | Estabelecimento, Sistema                                                  |
| **Pré-condições**      | O estabelecimento não possui conta cadastrada.                            |
| **Descrição Detalhada** | 1. O estabelecimento acessa a tela de cadastro. <br> 2. Preenche nome, CNPJ, telefone, e-mail, senha e endereço. <br> 3. O sistema aplica máscara automática nos campos de CNPJ e telefone. <br> 4. O sistema valida todos os campos obrigatórios. <br> 5. O estabelecimento avança para a segunda etapa. <br> 6. Preenche descrição, horário de início e fim do funcionamento. <br> 7. Opcionalmente, adiciona uma foto. <br> 8. O sistema envia os dados à API via POST. <br> 9. O estabelecimento é redirecionado para a tela de login. |
| **Pós-condições**      | Conta do estabelecimento criada com sucesso.                              |
| **Exceções / Cursos Alternativos** | 4a. Campo obrigatório vazio — o sistema exibe mensagem de erro e bloqueia o avanço. <br> 4b. CNPJ incompleto (menos de 18 caracteres) — o sistema exibe mensagem de erro. <br> 4c. Telefone incompleto (menos de 15 caracteres) — o sistema exibe mensagem de erro. <br> 8a. E-mail já cadastrado — a API retorna erro e o sistema exibe mensagem informativa. |
| **Interface**          | Tela de cadastro em duas etapas: dados básicos e dados de perfil, com campos com máscara, upload de foto e botões de avançar e confirmar. |
| **Requisitos Não Funcionais** | RF-N01 — Os dados devem ser enviados via HTTPS. <br> RF-N02 — O sistema deve responder em até 3 segundos. |
| **Use Cases Relacionados** | <<include>> UC-006 (Fazer Login — Estabelecimento) |

---

## UC-006 — Fazer Login (Estabelecimento)

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-006                                                                    |
| **Nome**               | Fazer Login (Estabelecimento)                                             |
| **Sumário**            | Permite que o estabelecimento autentique-se na plataforma.               |
| **Atores**             | Estabelecimento, Sistema                                                  |
| **Pré-condições**      | O estabelecimento possui conta cadastrada.                                |
| **Descrição Detalhada** | 1. O estabelecimento acessa a tela de login. <br> 2. Informa e-mail e senha. <br> 3. O sistema envia as credenciais à API via POST. <br> 4. A API valida as credenciais e retorna os dados do estabelecimento. <br> 5. O sistema salva a sessão no localStorage. <br> 6. O estabelecimento é redirecionado ao painel de ofertas. |
| **Pós-condições**      | Estabelecimento autenticado com sessão ativa.                            |
| **Exceções / Cursos Alternativos** | 3a. Credenciais inválidas — a API retorna erro e o sistema exibe mensagem de erro. <br> 3b. Falha de conexão — o sistema exibe mensagem de erro de servidor. |
| **Interface**          | Tela de login com campos de e-mail, senha e botão de entrar.             |
| **Requisitos Não Funcionais** | RF-N01 — A senha não deve ser exibida em texto puro na interface. <br> RF-N02 — O sistema deve responder em até 3 segundos. |
| **Use Cases Relacionados** | <<extend>> UC-007 (Editar Perfil — Estabelecimento) <br> <<extend>> UC-008 (Cadastrar Oferta) |

---

## UC-007 — Editar Perfil (Estabelecimento)

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-007                                                                    |
| **Nome**               | Editar Perfil (Estabelecimento)                                           |
| **Sumário**            | Permite que o estabelecimento atualize seus dados cadastrais e foto.     |
| **Atores**             | Estabelecimento, Sistema                                                  |
| **Pré-condições**      | O estabelecimento está autenticado.                                       |
| **Descrição Detalhada** | 1. O estabelecimento acessa a tela de edição de perfil. <br> 2. O sistema preenche os campos com os dados atuais. <br> 3. O estabelecimento altera os campos desejados. <br> 4. Opcionalmente, seleciona uma nova foto. <br> 5. O sistema exibe preview da nova foto. <br> 6. O estabelecimento confirma as alterações. <br> 7. O sistema envia os dados à API via PUT, incluindo a foto atual caso nenhuma nova seja selecionada. <br> 8. O sistema atualiza os dados no localStorage. <br> 9. O estabelecimento é redirecionado para a tela de perfil. |
| **Pós-condições**      | Dados do estabelecimento atualizados na base e no localStorage.          |
| **Exceções / Cursos Alternativos** | 7a. Erro na API — o sistema exibe mensagem de erro e permanece na tela. <br> 7b. Falha de conexão — o sistema exibe mensagem de erro de servidor. |
| **Interface**          | Tela de edição com campos pré-preenchidos, área de upload de foto com preview e botão de salvar. |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N04 — Fotos devem ser salvas no servidor e referenciadas por nome de arquivo. |
| **Use Cases Relacionados** | <<include>> UC-006 (Fazer Login — Estabelecimento) |

---

## UC-008 — Cadastrar Oferta

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-008                                                                    |
| **Nome**               | Cadastrar Oferta                                                          |
| **Sumário**            | Permite que o estabelecimento publique uma nova oferta vinculada a um produto. |
| **Atores**             | Estabelecimento, Sistema                                                  |
| **Pré-condições**      | O estabelecimento está autenticado e possui ao menos um produto cadastrado. |
| **Descrição Detalhada** | 1. O estabelecimento acessa a tela de cadastro de oferta. <br> 2. Abre o modal de busca de produtos. <br> 3. Busca e seleciona um produto existente. <br> 4. Preenche nome, categoria, preço promocional, quantidade, validade, data fim, horário limite e status. <br> 5. Opcionalmente, adiciona uma foto da oferta. <br> 6. Confirma o cadastro. <br> 7. O sistema envia os dados à API via POST. <br> 8. O estabelecimento é redirecionado ao painel de ofertas. |
| **Pós-condições**      | Oferta cadastrada e disponível no sistema com o status definido.         |
| **Exceções / Cursos Alternativos** | 3a. Nenhum produto encontrado — o sistema exibe mensagem informativa. <br> 7a. Erro na API — o sistema exibe mensagem de erro. <br> 7b. Falha de conexão — o sistema exibe mensagem de erro de servidor. |
| **Interface**          | Tela de cadastro de oferta com modal de busca de produtos, campos de formulário, upload de foto e botão de confirmar. |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N04 — Fotos devem ser salvas no servidor. |
| **Use Cases Relacionados** | <<include>> UC-006 (Fazer Login — Estabelecimento) |

---

## UC-009 — Visualizar Ofertas (Usuário)

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-009                                                                    |
| **Nome**               | Visualizar Ofertas (Usuário)                                              |
| **Sumário**            | Permite que o usuário visualize e filtre as ofertas ativas disponíveis na plataforma. |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário está autenticado.                                               |
| **Descrição Detalhada** | 1. O usuário acessa a tela de ofertas. <br> 2. O sistema carrega todas as ofertas com status "ATIVA" e dentro da validade. <br> 3. O sistema carrega os dados dos estabelecimentos associados. <br> 4. O sistema exibe estatísticas: total, gratuitas e com desconto acima de 40%. <br> 5. O sistema exibe o status de funcionamento de cada estabelecimento (aberto/fechado) com base no horário atual. <br> 6. O usuário pode buscar por nome ou tipo, filtrar por categoria e filtrar por faixa de preço. |
| **Pós-condições**      | Lista de ofertas filtradas exibida ao usuário.                            |
| **Exceções / Cursos Alternativos** | 2a. Nenhuma oferta encontrada — o sistema exibe mensagem informativa. <br> 2b. Falha de conexão — o sistema exibe mensagem de erro. |
| **Interface**          | Tela de ofertas com cards, campo de busca, filtros de categoria e preço, badges de aberto/fechado e estatísticas. |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N05 — A listagem deve ser atualizada automaticamente ao aplicar filtros, sem recarregar a página. |
| **Use Cases Relacionados** | <<extend>> UC-010 (Ver Detalhes da Oferta) <br> <<extend>> UC-011 (Fazer Reserva) |

---

## UC-010 — Ver Detalhes da Oferta

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-010                                                                    |
| **Nome**               | Ver Detalhes da Oferta                                                    |
| **Sumário**            | Permite que o usuário visualize todas as informações de uma oferta antes de reservar. |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário está na tela de ofertas ou no perfil público de um estabelecimento. |
| **Descrição Detalhada** | 1. O usuário clica em uma oferta. <br> 2. O sistema abre um modal com: nome do fornecedor, foto da oferta, nome, categoria, descrição, preço base, preço promocional, quantidade disponível, validade e produtos vinculados. <br> 3. O usuário pode fechar o modal ou prosseguir para a reserva. |
| **Pós-condições**      | Detalhes da oferta exibidos ao usuário.                                   |
| **Exceções / Cursos Alternativos** | — |
| **Interface**          | Modal com foto, informações completas da oferta, lista de produtos vinculados, campo de quantidade e botão de reservar. |
| **Requisitos Não Funcionais** | RF-N05 — O modal deve abrir sem recarregar a página. |
| **Use Cases Relacionados** | <<include>> UC-009 (Visualizar Ofertas) <br> <<extend>> UC-011 (Fazer Reserva) |

---

## UC-011 — Fazer Reserva

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-011                                                                    |
| **Nome**               | Fazer Reserva                                                             |
| **Sumário**            | Permite que o usuário reserve uma oferta disponível dentro do horário de funcionamento do estabelecimento. |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário está autenticado. O estabelecimento está dentro do horário de funcionamento. A oferta possui quantidade disponível. |
| **Descrição Detalhada** | 1. O usuário visualiza os detalhes de uma oferta. <br> 2. Informa a quantidade desejada. <br> 3. Confirma a reserva. <br> 4. O sistema verifica o horário de funcionamento do estabelecimento. <br> 5. O sistema busca o ID do produto da oferta via API. <br> 6. O sistema gera um código numérico aleatório de 6 dígitos. <br> 7. O sistema registra o pedido com status "PENDENTE" via API via POST. <br> 8. O sistema exibe o código de retirada ao usuário. |
| **Pós-condições**      | Pedido registrado com status "PENDENTE" e código de retirada gerado.     |
| **Exceções / Cursos Alternativos** | 4a. Estabelecimento fechado — o sistema exibe mensagem com o horário de funcionamento e bloqueia a reserva. <br> 2a. Quantidade maior que o estoque — o sistema exibe mensagem de erro. <br> 5a. Produto da oferta não encontrado — o sistema exibe mensagem de erro. <br> 7a. Falha de conexão — o sistema exibe mensagem de erro de servidor. |
| **Interface**          | Modal de detalhes da oferta com campo numérico de quantidade e botão de confirmar reserva. |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N06 — O código gerado deve ter 6 dígitos numéricos únicos por pedido. |
| **Use Cases Relacionados** | <<include>> UC-010 (Ver Detalhes da Oferta) <br> <<extend>> UC-014 (Cancelar Pedido) |

---

## UC-012 — Visualizar Pedidos (Usuário)

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-012                                                                    |
| **Nome**               | Visualizar Pedidos (Usuário)                                              |
| **Sumário**            | Permite que o usuário visualize seus pedidos ativos e histórico de retiradas. |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário está autenticado.                                               |
| **Descrição Detalhada** | 1. O usuário acessa a tela de pedidos. <br> 2. O sistema carrega os pedidos via API. <br> 3. O sistema calcula o prazo de retirada para cada pedido pendente. <br> 4. O sistema descarta automaticamente reservas com prazo expirado. <br> 5. O sistema exibe contadores de total de pedidos e pedidos ativos. <br> 6. O usuário pode filtrar por status: Todos, Pendentes ou Retirados. |
| **Pós-condições**      | Lista de pedidos válidos exibida ao usuário.                              |
| **Exceções / Cursos Alternativos** | 2a. Nenhum pedido encontrado — o sistema exibe mensagem informativa. <br> 2b. Falha de conexão — o sistema exibe mensagem de erro. <br> 1a. Usuário não autenticado — o sistema redireciona para a tela de login. |
| **Interface**          | Tela de pedidos com cards, filtros de status e contadores de resumo.     |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N05 — O filtro deve ser aplicado sem recarregar a página. |
| **Use Cases Relacionados** | <<extend>> UC-013 (Ver Detalhes do Pedido) <br> <<extend>> UC-014 (Cancelar Pedido) |

---

## UC-013 — Ver Detalhes do Pedido (Usuário)

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-013                                                                    |
| **Nome**               | Ver Detalhes do Pedido (Usuário)                                          |
| **Sumário**            | Permite que o usuário visualize todas as informações de um pedido realizado. |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário está na tela de pedidos.                                        |
| **Descrição Detalhada** | 1. O usuário clica em um pedido. <br> 2. O sistema abre um modal com: fornecedor, oferta, quantidade, valor total, código de retirada, horário da reserva, prazo de retirada, status e produtos da oferta. |
| **Pós-condições**      | Detalhes completos do pedido exibidos ao usuário.                        |
| **Exceções / Cursos Alternativos** | — |
| **Interface**          | Modal com informações completas do pedido, código de retirada destacado, lista de produtos e botão de fechar. |
| **Requisitos Não Funcionais** | RF-N05 — O modal deve abrir sem recarregar a página. |
| **Use Cases Relacionados** | <<include>> UC-012 (Visualizar Pedidos) <br> <<extend>> UC-014 (Cancelar Pedido) |

---

## UC-014 — Cancelar Pedido

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-014                                                                    |
| **Nome**               | Cancelar Pedido                                                           |
| **Sumário**            | Permite que o usuário cancele um pedido com status "Pendente".           |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário está autenticado. O pedido selecionado possui status "Pendente". |
| **Descrição Detalhada** | 1. O usuário acessa os detalhes do pedido. <br> 2. Aciona o botão de cancelar. <br> 3. O sistema exibe uma caixa de confirmação. <br> 4. O usuário confirma o cancelamento. <br> 5. O sistema envia a requisição à API via PUT. <br> 6. O sistema recarrega a lista de pedidos. |
| **Pós-condições**      | Pedido cancelado e removido da listagem ativa do usuário.                |
| **Exceções / Cursos Alternativos** | 4a. O usuário cancela a ação — nenhuma alteração é realizada. <br> 5a. Falha de conexão — o sistema exibe mensagem de erro de servidor. |
| **Interface**          | Botão de cancelar no modal de detalhes do pedido com caixa de confirmação. |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. |
| **Use Cases Relacionados** | <<include>> UC-012 (Visualizar Pedidos) |

---

## UC-015 — Visualizar Pedidos Recebidos (Estabelecimento)

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-015                                                                    |
| **Nome**               | Visualizar Pedidos Recebidos (Estabelecimento)                            |
| **Sumário**            | Permite que o estabelecimento visualize os pedidos recebidos, excluindo cancelados e expirados. |
| **Atores**             | Estabelecimento, Sistema                                                  |
| **Pré-condições**      | O estabelecimento está autenticado.                                       |
| **Descrição Detalhada** | 1. O estabelecimento acessa o painel de pedidos. <br> 2. O sistema carrega todos os pedidos via API. <br> 3. O sistema exclui automaticamente pedidos cancelados. <br> 4. O sistema calcula o prazo de retirada e exclui os pedidos com prazo expirado. <br> 5. O sistema exibe contadores de total de pedidos e pendentes. <br> 6. O estabelecimento pode filtrar por status: Todos, Pendentes ou Retirados. |
| **Pós-condições**      | Lista de pedidos válidos exibida ao estabelecimento.                     |
| **Exceções / Cursos Alternativos** | 2a. Nenhum pedido encontrado — o sistema exibe mensagem informativa. <br> 2b. Falha de conexão — o sistema exibe mensagem de erro. <br> 1a. Estabelecimento não autenticado — o sistema redireciona para a tela de login. |
| **Interface**          | Painel de pedidos com cards, filtros de status e contadores de resumo.   |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N05 — O filtro deve ser aplicado sem recarregar a página. |
| **Use Cases Relacionados** | <<extend>> UC-016 (Confirmar Retirada) |

---

## UC-016 — Confirmar Retirada

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-016                                                                    |
| **Nome**               | Confirmar Retirada                                                        |
| **Sumário**            | Permite que o estabelecimento confirme a retirada de um pedido mediante validação do código do cliente. |
| **Atores**             | Estabelecimento, Sistema                                                  |
| **Pré-condições**      | O pedido possui status "Pendente". O cliente está presente com o código de retirada. |
| **Descrição Detalhada** | 1. O estabelecimento abre o modal de detalhes do pedido. <br> 2. Aciona o botão "Digitar código". <br> 3. O sistema exibe o campo de entrada do código. <br> 4. O estabelecimento informa o código fornecido pelo cliente. <br> 5. O sistema compara o código digitado com o código registrado no pedido. <br> 6. O sistema envia a requisição de confirmação à API via PUT. <br> 7. O sistema atualiza o status do pedido para "RETIRADO". <br> 8. A lista de pedidos é recarregada. |
| **Pós-condições**      | Pedido marcado como "RETIRADO" na base de dados.                         |
| **Exceções / Cursos Alternativos** | 5a. Código incorreto — o sistema exibe mensagem de erro e permanece na tela. <br> 4a. Campo de código vazio — o sistema exibe mensagem de alerta. <br> 6a. Falha de conexão — o sistema exibe mensagem de erro de servidor. |
| **Interface**          | Modal de pedido com botão de digitar código, campo de entrada e botão de confirmar retirada. |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N06 — A validação do código deve ser feita no front-end antes de acionar a API. |
| **Use Cases Relacionados** | <<include>> UC-015 (Visualizar Pedidos Recebidos) |

---

## UC-017 — Visualizar Perfil Público do Estabelecimento

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-017                                                                    |
| **Nome**               | Visualizar Perfil Público do Estabelecimento                              |
| **Sumário**            | Permite que o usuário acesse o perfil público de um estabelecimento e visualize suas ofertas ativas. |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário possui o link com o ID do estabelecimento.                      |
| **Descrição Detalhada** | 1. O usuário acessa a URL com o parâmetro `?id=`. <br> 2. O sistema extrai o ID da URL. <br> 3. O sistema carrega os dados do estabelecimento via API. <br> 4. O sistema carrega as ofertas ativas do estabelecimento via API. <br> 5. O sistema exibe nome, descrição, endereço, telefone, e-mail, horário e foto do estabelecimento. <br> 6. O sistema exibe as ofertas ativas com total de resultados. <br> 7. O usuário pode buscar e filtrar as ofertas por categoria. |
| **Pós-condições**      | Perfil público do estabelecimento e suas ofertas exibidos ao usuário.    |
| **Exceções / Cursos Alternativos** | 2a. ID não informado na URL — o sistema exibe mensagem de erro com opção de voltar. <br> 3a. Estabelecimento não encontrado — o sistema exibe mensagem de erro. <br> 4a. Falha de conexão — o sistema exibe mensagem de erro. |
| **Interface**          | Página de perfil público com foto, dados do estabelecimento, campo de busca, filtros de categoria e cards de ofertas. |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N05 — O filtro deve ser aplicado sem recarregar a página. |
| **Use Cases Relacionados** | <<extend>> UC-018 (Fazer Reserva pelo Perfil Público) |

---

## UC-018 — Fazer Reserva pelo Perfil Público

| Campo                  | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| **ID**                 | UC-018                                                                    |
| **Nome**               | Fazer Reserva pelo Perfil Público                                         |
| **Sumário**            | Permite que o usuário realize uma reserva diretamente pelo perfil público de um estabelecimento. |
| **Atores**             | Usuário, Sistema                                                          |
| **Pré-condições**      | O usuário está autenticado e está visualizando o perfil público de um estabelecimento. |
| **Descrição Detalhada** | 1. O usuário clica em "Ver detalhes" em uma oferta do perfil público. <br> 2. O sistema abre o modal com as informações da oferta. <br> 3. O usuário informa a quantidade desejada. <br> 4. O usuário confirma a reserva. <br> 5. O sistema executa o mesmo fluxo definido em UC-011 (Fazer Reserva). |
| **Pós-condições**      | Pedido registrado com status "PENDENTE" e código de retirada gerado.     |
| **Exceções / Cursos Alternativos** | 1a. Usuário não autenticado — o sistema redireciona para a tela de login. <br> 4a. Estabelecimento fechado — o sistema exibe mensagem com horário de funcionamento e bloqueia a reserva. |
| **Interface**          | Modal de detalhes da oferta com campo de quantidade e botão de reservar. |
| **Requisitos Não Funcionais** | RF-N02 — O sistema deve responder em até 3 segundos. <br> RF-N06 — O código gerado deve ter 6 dígitos numéricos únicos por pedido. |
| **Use Cases Relacionados** | <<include>> UC-011 (Fazer Reserva) <br> <<include>> UC-017 (Visualizar Perfil Público) |
![alt text](image-4.png)

## Requisitos

As tabelas que se seguem apresentam os requisitos funcionais e não funcionais que detalham o escopo do projeto.

### Requisitos Funcionais

| ID     | Descrição do Requisito                                                                                                              | Prioridade |
| ------ | ----------------------------------------------------------------------------------------------------------------------------------- | ---------- |
| RF-001 | Permitir que o usuário (cliente) realize cadastro informando nome, e-mail, senha, telefone, endereço e foto opcional                | ALTA       |
| RF-002 | Permitir que o usuário faça login com e-mail e senha                                                                                | ALTA       |
| RF-003 | Manter a sessão do usuário autenticado via localStorage                                                                             | ALTA       |
| RF-004 | Redirecionar para a tela de login caso o usuário não esteja autenticado                                                             | ALTA       |
| RF-005 | Permitir que o usuário realize logout, encerrando sua sessão                                                                        | ALTA       |
| RF-006 | Exibir os dados do perfil do usuário (nome, e-mail e foto)                                                                          | MÉDIA      |
| RF-007 | Permitir que o usuário edite seu perfil (nome, e-mail, senha, telefone, endereço e foto)                                            | MÉDIA      |
| RF-008 | Exibir preview da nova foto de perfil antes de salvar                                                                               | BAIXA      |
| RF-009 | Atualizar o localStorage após edição bem-sucedida do perfil do usuário                                                              | ALTA       |
| RF-010 | Permitir que o estabelecimento se cadastre em duas etapas: dados básicos e dados de perfil (descrição, horário e foto)              | ALTA       |
| RF-011 | Aplicar máscara automática ao campo CNPJ no formato XX.XXX.XXX/XXXX-XX                                                             | MÉDIA      |
| RF-012 | Aplicar máscara automática ao campo telefone no formato (XX) XXXXX-XXXX                                                            | MÉDIA      |
| RF-013 | Validar os campos obrigatórios no cadastro do estabelecimento antes de prosseguir para a próxima etapa                              | ALTA       |
| RF-014 | Permitir que o estabelecimento faça login com e-mail e senha                                                                        | ALTA       |
| RF-015 | Permitir que o estabelecimento realize logout                                                                                        | ALTA       |
| RF-016 | Exibir os dados do estabelecimento logado (nome, descrição, horário de funcionamento e foto)                                        | MÉDIA      |
| RF-017 | Permitir que o estabelecimento edite seu perfil (nome, CNPJ, telefone, e-mail, senha, endereço, descrição, horário e foto)          | MÉDIA      |
| RF-018 | Exibir preview da foto atual do estabelecimento e permitir troca por nova foto                                                      | BAIXA      |
| RF-019 | Permitir que o estabelecimento cadastre uma oferta vinculada a um produto, com nome, categoria, preços, quantidade, validade e foto  | ALTA       |
| RF-020 | Permitir buscar e selecionar um produto existente para vincular a uma oferta                                                         | ALTA       |
| RF-021 | Exibir as ofertas do estabelecimento logado, filtrando por validade e por ID do fornecedor                                          | ALTA       |
| RF-022 | Exibir os detalhes de uma oferta em modal, incluindo os produtos vinculados                                                          | MÉDIA      |
| RF-023 | Listar todas as ofertas com status "ATIVA" e dentro do prazo de validade para o usuário                                             | ALTA       |
| RF-024 | Exibir estatísticas das ofertas: total disponível, gratuitas e com desconto acima de 40%                                            | BAIXA      |
| RF-025 | Permitir busca de ofertas por nome ou categoria                                                                                      | MÉDIA      |
| RF-026 | Permitir filtro de ofertas por categoria                                                                                             | MÉDIA      |
| RF-027 | Permitir filtro de ofertas por faixa de preço (grátis, até R$ 10, até R$ 20, acima de R$ 20)                                       | MÉDIA      |
| RF-028 | Exibir o status de funcionamento do estabelecimento (aberto/fechado) com base no horário atual                                      | MÉDIA      |
| RF-029 | Permitir que o usuário faça uma reserva de oferta informando a quantidade desejada                                                   | ALTA       |
| RF-030 | Impedir a realização de reservas fora do horário de funcionamento do estabelecimento                                                 | ALTA       |
| RF-031 | Gerar automaticamente um código numérico de 6 dígitos para identificação de cada reserva                                            | ALTA       |
| RF-032 | Exibir os pedidos do usuário filtrando por status e descartando reservas com prazo de retirada expirado                             | ALTA       |
| RF-033 | Permitir filtro dos pedidos do usuário por status (Todos, Pendentes, Retirados)                                                     | MÉDIA      |
| RF-034 | Calcular e exibir o horário limite de retirada com base no horário da reserva e no prazo definido na oferta                         | ALTA       |
| RF-035 | Exibir os detalhes de um pedido em modal, incluindo os produtos da oferta                                                            | MÉDIA      |
| RF-036 | Permitir que o usuário cancele um pedido com status "Pendente"                                                                       | ALTA       |
| RF-037 | Exibir os pedidos recebidos pelo estabelecimento, excluindo os cancelados e os com prazo expirado                                   | ALTA       |
| RF-038 | Permitir filtro dos pedidos recebidos pelo estabelecimento por status                                                                | MÉDIA      |
| RF-039 | Exibir contadores de total de pedidos e de pedidos pendentes no painel do estabelecimento                                           | MÉDIA      |
| RF-040 | Permitir que o estabelecimento confirme a retirada de um pedido mediante digitação do código do cliente                             | ALTA       |
| RF-041 | Validar o código digitado pelo estabelecimento antes de confirmar a retirada, rejeitando códigos incorretos                         | ALTA       |
| RF-042 | Exibir o perfil público de um estabelecimento identificado via parâmetro de URL (?id=)                                              | MÉDIA      |
| RF-043 | Listar as ofertas ativas do estabelecimento na página de perfil público                                                              | MÉDIA      |
| RF-044 | Permitir busca e filtro por categoria nas ofertas exibidas no perfil público do estabelecimento                                     | MÉDIA      |
| RF-045 | Exibir o total de ofertas encontradas no perfil público do estabelecimento                                                           | BAIXA      |
| RF-046 | Permitir que o usuário faça uma reserva diretamente pelo perfil público do estabelecimento                                           | ALTA       |

## Ferramentas

Relação de ferramentas empregadas pelo grupo durante o projeto.

| Ambiente                    | Plataforma | Link de acesso                                       |
| --------------------------- | ---------- | ---------------------------------------------------- |
| Processo de Design Thinking | Miro       | [https://miro.com](https://miro.com)                 |
| Repositório de código       | GitHub     | [https://github.com](https://github.com)             |
| Desenvolvimento             | VS Code    | [https://vscode.dev](https://vscode.dev)             |
| Protótipo Interativo        | MarvelApp  | [https://marvelapp.com](https://marvelapp.com)       |
| Comunicação/Colaboração     | WhatsApp   | [https://web.whatsapp.com](https://web.whatsapp.com) |
| Protótipo Mobile            | MarvelApp  | [https://marvelapp.com](https://marvelapp.com)       |
| Comunicação/Comunidade      | Discord    | [https://discord.com](https://discord.com)           | 
## Gerenciamento do Projeto

Divisão de papéis no grupo e apresentação da estrutura da ferramenta de controle de tarefas (Kanban).

![alt text](image-25.png)
# Solução Implementada

Esta seção apresenta todos os detalhes da solução criada no projeto.

## Vídeo do Projeto

O vídeo a seguir traz uma apresentação do problema que a equipe está tratando e a proposta de solução. ⚠️ EXEMPLO ⚠️

[![Vídeo do projeto](images/video.png)](https://www.youtube.com/embed/70gGoFyGeqQ)

## Funcionalidades do Sistema

A seguir estão descritas todas as funcionalidades previstas na plataforma ReFood, organizadas por perfil de usuário.

---

### Usuário (Cliente)

| Funcionalidade         | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| Cadastro               | O usuário pode criar uma conta informando nome, e-mail, senha, telefone, endereço e foto opcional. |
| Login                  | O usuário pode autenticar-se na plataforma com e-mail e senha.            |
| Logout                 | O usuário pode encerrar sua sessão na plataforma.                         |
| Visualizar perfil      | O usuário pode visualizar seus dados cadastrados (nome, e-mail e foto).   |
| Editar perfil          | O usuário pode atualizar nome, e-mail, senha, telefone, endereço e foto.  |

---

### Estabelecimento (Empresa)

| Funcionalidade         | Descrição                                                                 |
| ---------------------- | ------------------------------------------------------------------------- |
| Cadastro               | O estabelecimento pode criar uma conta em duas etapas: dados básicos (nome, CNPJ, telefone, e-mail, senha, endereço) e dados de perfil (descrição, horário de funcionamento e foto). |
| Login                  | O estabelecimento pode autenticar-se na plataforma com e-mail e senha.    |
| Logout                 | O estabelecimento pode encerrar sua sessão na plataforma.                 |
| Visualizar perfil      | O estabelecimento pode visualizar seus dados cadastrados.                 |
| Editar perfil          | O estabelecimento pode atualizar todos os seus dados, incluindo foto.     |

---

### Ofertas

| Funcionalidade              | Descrição                                                                 |
| --------------------------- | ------------------------------------------------------------------------- |
| Cadastrar oferta            | O estabelecimento pode cadastrar uma oferta vinculada a um produto existente, definindo nome, categoria, preço base, preço promocional, quantidade, validade, data fim, horário limite e foto. |
| Selecionar produto          | O estabelecimento pode buscar e selecionar um produto cadastrado para vincular à oferta. |
| Listar ofertas (estabelecimento) | O estabelecimento visualiza apenas suas próprias ofertas, filtradas por validade. |
| Listar ofertas (usuário)    | O usuário visualiza todas as ofertas ativas e dentro do prazo de validade. |
| Filtrar por categoria       | O usuário pode filtrar as ofertas exibidas por categoria.                 |
| Filtrar por preço           | O usuário pode filtrar ofertas por faixa de preço: grátis, até R$ 10, até R$ 20 ou acima de R$ 20. |
| Buscar oferta               | O usuário pode buscar ofertas por nome ou categoria via campo de texto.   |
| Ver detalhes da oferta      | O usuário pode visualizar os detalhes completos de uma oferta em modal, incluindo os produtos vinculados. |
| Ver estatísticas            | O usuário visualiza estatísticas das ofertas disponíveis: total, gratuitas e com desconto acima de 40%. |
| Status de funcionamento     | O sistema exibe se o estabelecimento está aberto ou fechado com base no horário atual. |

---

### Pedidos e Reservas

| Funcionalidade              | Descrição                                                                 |
| --------------------------- | ------------------------------------------------------------------------- |
| Fazer reserva               | O usuário pode reservar uma oferta informando a quantidade desejada.      |
| Cancelar reserva            | O usuário pode cancelar um pedido com status "Pendente".                  |
| Listar pedidos (usuário)    | O usuário visualiza seus pedidos, com filtragem por status e exclusão automática de reservas expiradas. |
| Filtrar pedidos por status  | O usuário pode filtrar seus pedidos por status: Todos, Pendentes ou Retirados. |
| Ver detalhes do pedido      | O usuário pode visualizar os detalhes de um pedido em modal, incluindo o código de retirada e os produtos da oferta. |
| Calcular prazo de retirada  | O sistema calcula e exibe automaticamente o horário limite de retirada com base no horário da reserva e no prazo da oferta. |
| Listar pedidos (estabelecimento) | O estabelecimento visualiza os pedidos recebidos, excluindo cancelados e expirados. |
| Filtrar pedidos recebidos   | O estabelecimento pode filtrar os pedidos recebidos por status.           |
| Contadores de pedidos       | O painel do estabelecimento exibe o total de pedidos e a quantidade de pendentes. |
| Confirmar retirada          | O estabelecimento pode confirmar a retirada de um pedido inserindo o código fornecido pelo cliente. |
| Validar código de retirada  | O sistema valida o código digitado antes de confirmar a retirada, rejeitando códigos incorretos. |

---

### Perfil Público do Estabelecimento

| Funcionalidade              | Descrição                                                                 |
| --------------------------- | ------------------------------------------------------------------------- |
| Visualizar perfil público   | O usuário pode acessar o perfil público de qualquer estabelecimento via URL com parâmetro `?id=`. |
| Listar ofertas do perfil    | O perfil público exibe todas as ofertas ativas do estabelecimento.        |
| Buscar e filtrar ofertas    | O usuário pode buscar e filtrar as ofertas exibidas no perfil público por categoria. |
| Exibir total de ofertas     | O sistema exibe a quantidade de ofertas encontradas no perfil público.    |
| Reservar pelo perfil público | O usuário pode fazer uma reserva diretamente pela página de perfil público do estabelecimento. |

---
## Diagramas de Pacotes
![alt text](image-2.png)
---
---
## Diagramas de Dominio
![alt text](image-3.png)
---
## Diagramas de Classes
![alt text](image-1.png)

 **Estabelecimento** 
+--------------------------+    +--------------------------+    +--------------------------+
|EstabelecimentoBoundary   |    |EstabelecimentoService    |    |Estabelecimento           |
+--------------------------+    +--------------------------+    +--------------------------+
|+exibirCadastro()         |    |+cadastrar()             |    |-id:int                  |
|+enviarCadastro()         |    |+login()                 |    |-nome:String             |
|+exibirLogin()            |    |+listar()                |    |-cnpj:String             |
|+enviarLogin()            |    |+buscarPorId()           |    |-telefone:String         |
|+exibirLista()            |    +--------------------------+    |-email:String            |
|+visualizarEstabelecimento()|                                 |-senha:String            |
+--------------------------+                                 |-endereco:String         |
                                                            |-descricao:String        |
                                                             |-foto:String             |
                                                            |-horarioComeco:Time      |
                                                            |-horarioFim:Time         |
                                                            +--------------------------+
+----------------------+      +----------------------+      +----------------------+
|EstabelecimentoBoundary|----->|EstabelecimentoService|----->|Estabelecimento      |
+----------------------+      +----------------------+      +----------------------+       

OFERTA

+--------------------------+    +--------------------------+    +--------------------------+
|OfertaBoundary            |    |OfertaService            |    |Oferta                    |
+--------------------------+    +--------------------------+    +--------------------------+
|+exibirCadastro()         |    |+cadastrar()             |    |-id:int                   |
|+enviarCadastro()         |    |+listar()                |    |-nome:String              |
|+exibirLista()            |    |+listarProdutos()        |    |-descricao:String         |
|+visualizarOferta()       |    |+listarProdutoOferta()   |    |-tipo:String              |
|+editarOferta()           |    |+deletar()               |    |-precoBase:double         |
|+removerOferta()          |    |+atualizar()             |    |-precoPromocional:double  |
+--------------------------+    |+listarProdutosOferta()  |    |-validade:String          |
                                +--------------------------+    |-quantidade:int          |
                                                              |-status:String           |
                                                              |-dataI:String            |
                                                              |-dataF:String            |
                                                              |-horarioLimite:String    |
                                                              |-foto:String             |
                                                              |-fornecedorId:int        |
                                                              +--------------------------+

+----------------------+      +----------------------+      +----------------------+
|OfertaBoundary        |----->|OfertaService         |----->|Oferta               |
+----------------------+      +----------------------+      +----------------------+
PEDIDO

+--------------------------+    +--------------------------+    +--------------------------+
|PedidoBoundary            |    |PedidoService            |    |Pedido                    |
+--------------------------+    +--------------------------+    +--------------------------+
|+exibirPedidos()          |    |+insert()                |    |-id:int                   |
|+visualizarPedido()       |    |+get()                   |    |-usuarioId:int            |
|+criarPedido()            |    |+getAll()                |    |-ofertaProdutoId:int      |
|+cancelarPedido()         |    |+listarPorUsuario()      |    |-quantidade:int           |
|+confirmarRetirada()      |    |+listarPorFornecedor()   |    |-valor:double             |
|+listarMeusPedidos()      |    |+update()               |    |-status:String            |
+--------------------------+    |+retirar()              |    |-codigo:String            |
                                |+delete()               |    |-data:String              |
                                +--------------------------+    |-horario:String           |
                                                              +--------------------------+

+----------------------+      +----------------------+      +----------------------+
|PedidoBoundary        |----->|PedidoService         |----->|Pedido               |
+----------------------+      +----------------------+      +----------------------+
PRODUTO

+--------------------------+    +--------------------------+    +--------------------------+
|ProdutoBoundary           |    |ProdutoService           |    |Produto                   |
+--------------------------+    +--------------------------+    +--------------------------+
|+exibirCadastro()         |    |+cadastrar()             |    |-id:int                   |
|+enviarCadastro()         |    |+listar()                |    |-nome:String              |
|+exibirProdutos()         |    +--------------------------+    |-descricao:String         |
|+visualizarProduto()      |                                  |-foto:String              |
+--------------------------+                                  +--------------------------+

+----------------------+      +----------------------+      +----------------------+
|ProdutoBoundary       |----->|ProdutoService        |----->|Produto              |
+----------------------+      +----------------------+      +----------------------+
USUARIO

+--------------------------+    +--------------------------+    +--------------------------+
|UsuarioBoundary           |    |UsuarioService           |    |Usuario                   |
+--------------------------+    +--------------------------+    +--------------------------+
|+exibirCadastro()         |    |+cadastrar()             |    |-id:int                   |
|+enviarCadastro()         |    |+listar()                |    |-nome:String              |
|+exibirLogin()            |    |+atualizar()             |    |-email:String             |
|+enviarLogin()            |    |+login()                 |    |-senha:String             |
|+exibirPerfil()           |    +--------------------------+    |-telefone:String          |
|+editarPerfil()           |                                  |-endereco:String          |
+--------------------------+                                  |-foto:String              |
                                                            |-lat:double              |
                                                            |-lon:double              |
                                                            |-dataCadastro:String     |
                                                            +--------------------------+

+----------------------+      +----------------------+      +----------------------+
|UsuarioBoundary       |----->|UsuarioService        |----->|Usuario              |
+----------------------+      +----------------------+      +----------------------+
USUARIO

+--------------------------+    +--------------------------+    +--------------------------+
|UsuarioBoundary           |    |UsuarioService           |    |Usuario                   |
+--------------------------+    +--------------------------+    +--------------------------+
|+exibirCadastro()         |    |+cadastrar()             |    |-id:int                   |
|+enviarCadastro()         |    |+listar()                |    |-nome:String              |
|+exibirLogin()            |    |+atualizar()             |    |-email:String             |
|+enviarLogin()            |    |+login()                 |    |-senha:String             |
|+exibirPerfil()           |    +--------------------------+    |-telefone:String          |
|+editarPerfil()           |                                  |-endereco:String          |
+--------------------------+                                  |-foto:String              |
                                                            |-lat:double              |
                                                            |-lon:double              |
                                                            |-dataCadastro:String     |
                                                            +--------------------------+

+----------------------+      +----------------------+      +----------------------+
|UsuarioBoundary       |----->|UsuarioService        |----->|Usuario              |
+----------------------+      +----------------------+      +----------------------+
---
**Imagens diagramas**
![alt text](image-2.png)
![alt text](image-3.png)
![alt text](image-4.png)
## Estruturas de Dados

A seguir estão as estruturas de dados associadas às principais entidades do sistema.

---

##### Estrutura de Dados - Usuário
Registro dos usuários clientes da plataforma.
```json
{
  "id": 1,
  "nome": "João Silva",
  "email": "joao@email.com",
  "senha": "123456",
  "telefone": "(31) 99999-9999",
  "foto": "https://refood.com/fotos/usuario1.png",
  "endereco": "Rua A, Belo Horizonte - MG",
  "latitude": -19.912998,
  "longitude": -43.940933,
  "data_cadastro": "2026-05-21 14:30:00"
}
```

---

##### Estrutura de Dados - Fornecedor
Registro dos fornecedores parceiros responsáveis pelas ofertas de produtos e refeições.
```json
{
  "id": 1,
  "nome": "Padaria Central",
  "email": "contato@padariacentral.com",
  "senha": "123456",
  "cnpj": "12.345.678/0001-90",
  "telefone": "(31) 98888-8888",
  "foto": "https://refood.com/fotos/fornecedor1.png",
  "endereco": "Av. Brasil, Belo Horizonte - MG",
  "latitude": -19.920000,
  "longitude": -43.950000,
  "horario_funcionamento": "08:00 às 22:00",
  "status": "ATIVO",
  "data_cadastro": "2026-05-21 10:00:00"
}
```

---

##### Estrutura de Dados - Produto
Registro dos produtos cadastrados no sistema.
```json
{
  "id": 1,
  "nome": "Combo de Salgados",
  "descricao": "Pacote com salgados variados do dia",
  "foto": "https://refood.com/fotos/produto1.png"
}
```

---

##### Estrutura de Dados - Oferta
Registro das ofertas disponibilizadas pelos fornecedores.
```json
{
  "id": 1,
  "fornecedor_id": 1,
  "nome": "Oferta do Dia",
  "descricao": "Produtos com desconto para retirada até o final do dia",
  "status": "DISPONIVEL",
  "preco_base": 30.00,
  "preco_promocional": 15.00,
  "validade": "2026-05-21",
  "data_inicio": "2026-05-21 08:00:00",
  "data_fim": "2026-05-21 20:00:00",
  "horario_limite": "20:00:00",
  "foto": "https://refood.com/fotos/oferta1.png"
}
```

---

##### Estrutura de Dados - Oferta Produto
Registro da relação entre ofertas e produtos.
```json
{
  "id": 1,
  "oferta_id": 1,
  "produto_id": 1,
  "quantidade": 5
}
```

---

##### Estrutura de Dados - Pedido
Registro dos pedidos realizados pelos usuários.
```json
{
  "id": 1,
  "usuario_id": 1,
  "oferta_produto_id": 1,
  "quantidade": 2,
  "valor": 30.00,
  "status": "CONFIRMADO",
  "data": "2026-05-21",
  "horario": "18:30:00"
}
```

##### Estrutura de Dados - Usuários 

Registro dos usuários do sistema utilizados para login e para o perfil do sistema

```json
 {
  "id": 1,
  "nome": "João Silva",
  "email": "joao@email.com",
  "senha": "123456",
  "telefone": "(31) 99999-9999",
  "foto": "https://refood.com/fotos/usuario1.png",
  "endereco": "Rua A, Belo Horizonte - MG",
  "latitude": -19.912998,
  "longitude": -43.940933,
  "data_cadastro": "2026-05-21 14:30:00"
}
```
##### Estrutura de Dados - Fornecedor
Registro dos fornecedores parceiros responsáveis pelas ofertas de produtos e refeições.
```json
 
  {
  "id": 1,
  "nome": "Padaria Central",
  "email": "contato@padariacentral.com",
  "senha": "123456",
  "cnpj": "12.345.678/0001-90",
  "telefone": "(31) 98888-8888",
  "foto": "https://refood.com/fotos/fornecedor1.png",
  "endereco": "Av. Brasil, Belo Horizonte - MG",
  "latitude": -19.920000,
  "longitude": -43.950000,
  "horario_funcionamento": "08:00 às 22:00",
  "status": "ATIVO",
  "data_cadastro": "2026-05-21 10:00:00"
}

```
##### Estrutura de Dados - Produto
Registro dos produtos cadastrados no sistema.
```json
{
  "id": 1,
  "nome": "Combo de Salgados",
  "descricao": "Pacote com salgados variados do dia",
  "foto": "https://refood.com/fotos/produto1.png"
} 
```
##### Estrutura de Dados - Oferta
Registro das ofertas disponibilizadas pelos fornecedores.
```json
{
  "id": 1,
  "fornecedor_id": 1,
  "nome": "Oferta do Dia",
  "descricao": "Produtos com desconto para retirada até o final do dia",
  "status": "DISPONIVEL",
  "preco_base": 30.00,
  "preco_promocional": 15.00,
  "validade": "2026-05-21",
  "data_inicio": "2026-05-21 08:00:00",
  "data_fim": "2026-05-21 20:00:00",
  "horario_limite": "20:00:00",
  "foto": "https://refood.com/fotos/oferta1.png"
}
```
##### Estrutura de Dados - Oferta Produto
Registro da relação entre ofertas e produtos.
```json
{
  "id": 1,
  "oferta_id": 1,
  "produto_id": 1,
  "quantidade": 5
}
```
##### Estrutura de Dados - Pedido
Registro dos pedidos realizados pelos usuários.
```json
{
  "id": 1,
  "usuario_id": 1,
  "oferta_produto_id": 1,
  "quantidade": 2,
  "valor": 30.00,
  "status": "CONFIRMADO",
  "data": "2026-05-21",
  "horario": "18:30:00"
}
```
## Sistema Inteligente de Geração de Imagens

O ReFood possui um módulo de Inteligência Artificial destinado à geração automática de imagens para produtos cadastrados na plataforma. Essa funcionalidade utiliza o modelo **FLUX.2-pro**, disponibilizado por meio da plataforma **Azure AI Foundry**.

Durante o cadastro de uma oferta ou produto, o usuário pode fornecer uma descrição textual contendo características visuais do item, como ingredientes, aparência, cores e apresentação. Essa descrição é enviada pelo backend para a API do modelo de IA através de uma requisição HTTP.

Após o processamento da descrição, o modelo gera uma imagem correspondente ao conteúdo informado. A imagem retornada é convertida para o formato PNG e armazenada no servidor da aplicação, tornando-se disponível para exibição nas páginas do sistema.

Essa abordagem reduz a necessidade de fotografias próprias por parte dos estabelecimentos, facilitando o cadastro de produtos e contribuindo para uma experiência mais acessível e eficiente. Além disso, a funcionalidade auxilia pequenos comerciantes na divulgação visual de seus produtos, permitindo a criação rápida de imagens ilustrativas com qualidade adequada para uso na plataforma.
# Módulos e Apis
# Módulos e APIs

O sistema **ReFood** utiliza uma arquitetura modular, composta por diferentes camadas responsáveis pela organização das funcionalidades da aplicação. Além disso, integra bibliotecas e APIs que fornecem recursos de persistência de dados, segurança, comunicação HTTP e Inteligência Artificial.

## Módulos do Sistema

### App

Responsável pela inicialização da aplicação e configuração dos serviços necessários para seu funcionamento.

### Controller

Camada responsável por receber as requisições dos usuários, processar as entradas e encaminhar as operações para as regras de negócio.

### Model

Contém as entidades do sistema, representando os objetos do domínio da aplicação, como usuários, produtos, pedidos e demais registros.

### DAO (Data Access Object)

Responsável pelo acesso ao banco de dados, realizando operações de consulta, inserção, atualização e remoção de informações.

### Service

Implementa as regras de negócio da aplicação e realiza integrações com serviços externos, como APIs de Inteligência Artificial.

### Resources

Armazena arquivos estáticos utilizados pela interface da aplicação, incluindo páginas HTML, folhas de estilo CSS, scripts JavaScript e imagens.

## APIs e Bibliotecas Utilizadas

### Spark Java

Framework web utilizado para criação das rotas HTTP e gerenciamento das requisições da aplicação.

**Função:** Desenvolvimento da camada web e das rotas da aplicação.

### PostgreSQL JDBC Driver

Driver responsável pela comunicação entre a aplicação Java e o banco de dados PostgreSQL.

**Função:** Persistência e recuperação de dados.

### BCrypt

Biblioteca utilizada para criptografia de senhas dos usuários.

**Função:** Garantir a segurança das credenciais armazenadas no sistema.

### Gson

Biblioteca para conversão de objetos Java em JSON e vice-versa.

**Função:** Manipulação e troca de dados em formato JSON.

### Apache HttpClient

Biblioteca utilizada para realizar requisições HTTP para serviços externos.

**Função:** Consumo de APIs externas.

### Azure OpenAI

Biblioteca utilizada para integração com os serviços de Inteligência Artificial da Microsoft Azure.

**Função:** Geração de conteúdo e imagens por meio de modelos de IA.

### SLF4J Simple

Biblioteca responsável pelo registro de logs da aplicação.

**Função:** Monitoramento, depuração e rastreamento de eventos do sistema.

## Resumo

| Tecnologia        | Categoria               | Finalidade                           |
| ----------------- | ----------------------- | ------------------------------------ |
| Spark Java        | Framework Web           | Gerenciamento de rotas e requisições |
| PostgreSQL JDBC   | Banco de Dados          | Comunicação com PostgreSQL           |
| BCrypt            | Segurança               | Criptografia de senhas               |
| Gson              | Manipulação de Dados    | Conversão de objetos e JSON          |
| Apache HttpClient | Comunicação HTTP        | Consumo de APIs externas             |
| Azure OpenAI      | Inteligência Artificial | Geração de conteúdo e imagens        |
| SLF4J Simple      | Logs                    | Registro de eventos da aplicação     |


# Referências

- UNEP. Food Waste Index Report 2024. Disponível em: https://www.unep.org/resources/publication/food-waste-index-report-2024. Acesso em: 11 jun. 2026.

- FAO. The State of Food Security and Nutrition in the World 2024. Disponível em: https://www.fao.org/publications/fao-flagship-publications/the-state-of-food-security-and-nutrition-in-the-world. Acesso em: 11 jun. 2026.

- IBGE. Mais de dois milhões de lares saem da insegurança alimentar em 2024. Disponível em: https://agenciadenoticias.ibge.gov.br/agencia-noticias/2012-agencia-de-noticias/noticias/44728-mais-de-dois-milhoes-de-lares-saem-da-inseguranca-alimentar-em-2024. Acesso em: 11 jun. 2026.

- Open-Meteo. API Pública de Previsão do Tempo. Disponível em: https://open-meteo.com/. Acesso em: 11 jun. 2026.

- FAO. Food Wastage Footprint: Impacts on Natural Resources. Disponível em: https://openknowledge.fao.org/handle/20.500.14283/i3342e. Acesso em: 11 jun. 2026.

- Senado Federal. Paim alerta para desperdício de alimentos no Brasil. Disponível em: https://www12.senado.leg.br/noticias/materias/2024/10/16/paim-alerta-para-desperdicio-de-alimentos-no-brasil. Acesso em: 11 jun. 2026.

- Microsoft Azure AI Foundry. Disponível em: https://ai.azure.com/. Acesso em: 11 jun. 2026.

- Microsoft Azure AI Foundry Documentation. Disponível em: https://learn.microsoft.com/azure/ai-foundry/. Acesso em: 11 jun. 2026.

- Black Forest Labs. FLUX.2-pro. Disponível em: https://blackforestlabs.ai/. Acesso em: 11 jun. 2026.