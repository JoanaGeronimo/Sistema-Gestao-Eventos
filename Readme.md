# 🎓 Sistema de Gerenciamento de Eventos Acadêmicos

Sistema desktop desenvolvido em Java para gerenciamento de semanas acadêmicas e eventos institucionais, permitindo o controle de eventos, participantes, inscrições, responsáveis, organizadores, presença e geração de relatórios.

O projeto foi desenvolvido com foco na organização e automatização dos processos administrativos relacionados à realização de eventos acadêmicos, centralizando informações e facilitando o gerenciamento das atividades.

---

## 📌 Funcionalidades

### 🔐 Autenticação e controle de acesso
- Login de administradores e participantes.
- Validação de credenciais.
- Separação entre perfil administrativo e perfil de participante.
- Gerenciamento de dados da conta.
- Identificação dos usuários por suas respectivas credenciais.

### 📅 Gerenciamento de eventos
- Cadastro e consulta de semanas acadêmicas.
- Cadastro e gerenciamento de eventos.
- Visualização dos dados dos eventos.
- Gerenciamento de organizadores e responsáveis.
- Cancelamento de inscrições.
- Controle de carga horária dos eventos.

### 👥 Gerenciamento de participantes
- Cadastro e consulta de participantes.
- Armazenamento de informações pessoais e acadêmicas.
- Gerenciamento de inscrições.
- Consulta de eventos inscritos.
- Controle de presença nas atividades.

### 📝 Inscrições
- Realização de inscrições em eventos.
- Validação das regras de inscrição.
- Verificação de carga horária.
- Confirmação de inscrições realizadas.
- Cancelamento de inscrições.

### 📊 Relatórios e certificados
- Geração de relatórios utilizando JasperReports.
- Emissão de listas de presença.
- Consulta de informações dos eventos.
- Geração de documentos relacionados às atividades acadêmicas.

---

## 🔐 Níveis de acesso

O sistema possui dois perfis de autenticação, com funcionalidades destinadas a diferentes tipos de usuários.

### 1. Administrador

Perfil responsável pelas operações administrativas do sistema.

- Autenticação por login e senha.
- Acesso às funcionalidades administrativas.
- Gerenciamento de eventos e semanas acadêmicas.
- Gerenciamento de participantes.
- Administração de cursos, organizadores e responsáveis.
- Acompanhamento das informações relacionadas às atividades acadêmicas.

Os dados de autenticação dos administradores são armazenados na tabela `admins`.

### 2. Participante

Perfil destinado aos usuários que desejam participar dos eventos acadêmicos.

- Autenticação por usuário e senha.
- Cadastro e gerenciamento de informações pessoais.
- Consulta de eventos disponíveis.
- Realização de inscrições.
- Consulta de inscrições realizadas.
- Cancelamento de inscrições, conforme as regras do sistema.
- Consulta de informações relacionadas aos eventos.

Os participantes são armazenados na tabela `participantes` e identificados pelo prontuário, utilizado como chave primária.

### 3. Organizadores e responsáveis

Além dos dois perfis de autenticação, o sistema possui entidades específicas para representar os organizadores e responsáveis pelos eventos.

- **Organizadores:** associados às semanas acadêmicas e, opcionalmente, aos cursos.
- **Responsáveis:** estabelecem o relacionamento entre eventos e participantes designados como responsáveis.

A entidade `Responsaveis` relaciona um evento a um participante por meio de seus respectivos identificadores.

Esses registros representam funções dentro da organização dos eventos, não constituindo necessariamente níveis adicionais de autenticação.

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Aplicação |
|---|---|
| Java | Linguagem de programação |
| Java Swing | Interface gráfica desktop |
| JPA | Persistência de dados |
| EclipseLink | Implementação JPA |
| MySQL | Banco de dados relacional |
| JDBC | Conexão com o banco |
| JPQL | Consultas ao banco de dados |
| JasperReports | Geração de relatórios |
| Apache Ant | Automação de build |

O projeto pode ser desenvolvido ou executado em diferentes ambientes compatíveis com Java, não dependendo exclusivamente de uma IDE específica.

---

## 🏗️ Arquitetura do projeto

O sistema utiliza uma organização em camadas, separando as responsabilidades da aplicação.

```text
ProjetoFinal/
│
├── src/
│   ├── controle/       # Regras de negócio e controle
│   ├── modelo/         # Entidades e modelos do sistema
│   ├── visao/          # Interfaces gráficas
│   ├── relatorio/      # Relatórios e templates
│   ├── util/           # Classes utilitárias
│   └── META-INF/       # Configurações de persistência
│
├── lib/                # Bibliotecas externas
├── test/               # Testes
├── Imagens/            # Capturas de tela do sistema
├── nbproject/          # Configurações do projeto
├── build.xml           # Configuração do Apache Ant
├── manifest.mf
└── README.md
```

## 🗄️ Banco de dados

O sistema utiliza MySQL para armazenamento e gerenciamento das informações.

A persistência é realizada por meio da Java Persistence API (JPA), utilizando EclipseLink como implementação e EntityManager para operações de persistência.

**Unidade de persistência:** `ProjetoFinalPU`

**Banco de dados:** `evento`

### Principais entidades

| Entidade | Responsabilidade |
|---|---|
| `Admins` | Armazenamento das credenciais dos administradores. |
| `Participantes` | Dados pessoais, acadêmicos e credenciais dos participantes. |
| `Cursos` | Informações dos cursos. |
| `Eventos` | Cadastro e informações dos eventos acadêmicos. |
| `Semanas` | Gerenciamento das semanas acadêmicas. |
| `Matriculas` | Relacionamento e controle das inscrições dos participantes. |
| `Organizadores` | Organizadores associados às semanas acadêmicas e cursos. |
| `Responsaveis` | Associação entre eventos e participantes responsáveis. |
| `Presencas` | Registros relacionados ao controle de presença. |

### Relacionamentos entre entidades

A modelagem utiliza relacionamentos JPA para representar as associações entre os dados.

- `Participantes` possui relacionamento com `Cursos`.
- `Participantes` possui relacionamento com `Matriculas`.
- `Organizadores` possui relacionamento com `Semanas` e `Cursos`.
- `Responsaveis` possui relacionamento com `Eventos` e `Participantes`.

Também são utilizadas chaves primárias compostas em entidades como `Organizadores` e `Responsaveis`, por meio de `@IdClass`.

O arquivo `META-INF/sql.sql` contém instruções SQL utilizadas na preparação e inicialização do banco de dados.

---

## 🖥️ Demonstração do sistema

A seguir, algumas telas da aplicação.

### 1. Autenticação

Tela de autenticação e validação de credenciais dos usuários.

![Tela de login](Imagens/img_tela_erro_login.png)

![Login realizado](Imagens/img_tela_login_realizado.png)

### 2. Menu principal

Interface principal de navegação do sistema.

![Menu principal](Imagens/img_menu.png)

### 3. Gerenciamento de semanas acadêmicas

Consulta das informações relacionadas às semanas acadêmicas.

![Dados da semana](Imagens/img_dados_semana.png)

### 4. Dados da conta

Visualização das informações da conta do usuário.

![Dados da conta](Imagens/img_dados_conta.png)

### 5. Inscrição em eventos

Visualização dos dados de um evento e realização de inscrição.

![Dados do evento e inscrição](Imagens/img_tela_dados_evento_inscricao.png)

![Inscrição realizada](Imagens/img_inscricao_realizada.png)

### 6. Cancelamento de inscrição

Visualização das informações e cancelamento de uma inscrição.

![Dados do evento e cancelamento de inscrição](Imagens/img_tela_dados_evento_cancelar_inscricao.png)

### 7. Validação de carga horária

Demonstração da validação de carga horária durante o processo de inscrição.

![Erro de carga horária](Imagens/img_tela_com_erro_carga-horaria.png)

---

## ⚙️ Instalação e execução

### Pré-requisitos

Antes de executar o projeto, é necessário ter:

- Java JDK compatível com o projeto.
- MySQL Server.
- Driver JDBC do MySQL.
- Bibliotecas utilizadas pela aplicação.

É possível utilizar uma IDE de sua preferência, como IntelliJ IDEA, Eclipse ou Apache NetBeans.

### 1. Clonar o repositório

```bash
git clone URL_DO_REPOSITORIO
```

Entre na pasta do projeto:

```bash
cd ProjetoFinal
```

### 2. Configurar o banco de dados

1. Inicie o servidor MySQL.
2. Crie o banco de dados `evento`.
3. Execute o script `META-INF/sql.sql`, caso contenha a estrutura e os dados iniciais necessários.
4. Configure as credenciais de acesso ao banco de dados.
5. Verifique as configurações da unidade de persistência `ProjetoFinalPU`.

Certifique-se também de que o driver JDBC do MySQL esteja disponível nas bibliotecas do projeto.

### 3. Abrir o projeto

Abra a pasta do projeto em uma IDE compatível com Java ou configure a compilação utilizando Apache Ant.

Verifique se as bibliotecas externas e as configurações de persistência estão corretamente disponíveis.

### 4. Executar a aplicação

Identifique a classe principal da aplicação e execute-a após a configuração do ambiente e do banco de dados.

Caso utilize Apache Ant, o arquivo `build.xml` disponibiliza as configurações de compilação e execução do projeto.

---

## 📊 Relatórios com JasperReports

O sistema utiliza JasperReports para a geração de relatórios a partir das informações armazenadas no banco de dados.

Essa integração permite transformar os dados dos eventos em documentos estruturados, facilitando o acompanhamento das atividades acadêmicas e o controle administrativo.

Os relatórios auxiliam em processos como consulta de informações, controle de participantes e organização de listas de presença.

---

## 🔒 Considerações sobre segurança

O sistema implementa autenticação por credenciais e diferencia os perfis de administrador e participante.

As consultas de autenticação utilizam consultas nomeadas JPA (`@NamedQuery`) e JPQL para validar as credenciais informadas.

Para utilização em ambiente de produção, recomenda-se aprimorar os mecanismos de segurança, incluindo:

- Armazenamento de senhas com algoritmos próprios para hash de senhas.
- Validação de permissões nas operações administrativas.
- Proteção dos dados pessoais dos participantes.
- Validação e tratamento das entradas fornecidas pelos usuários.

---

## 🎯 Objetivo do projeto

O objetivo é oferecer uma solução para facilitar a administração de eventos e semanas acadêmicas, centralizando informações e automatizando atividades que normalmente seriam realizadas manualmente.

O desenvolvimento também permitiu aplicar conceitos de programação orientada a objetos, arquitetura em camadas, persistência de dados, integração com banco de dados relacional e geração de relatórios.

---

## 👩‍💻 Desenvolvimento

**Projeto:** Sistema de Gerenciamento de Eventos Acadêmicos

**Linguagem:** Java

**Banco de dados:** MySQL

**Interface:** Java Swing

**Persistência:** JPA / EclipseLink

**Relatórios:** JasperReports

**Build:** Apache Ant