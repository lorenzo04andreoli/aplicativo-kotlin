# Documento descritivo da proposta do aplicativo

## Nome do aplicativo
Mercadinho Comunitario

## Empresa atendida
O aplicativo foi pensado para um pequeno mercadinho de bairro que vende produtos essenciais e oferece servicos simples para moradores da comunidade, como cestas de hortifruti, kits de lanche e entregas locais.

## Problema identificado
Pequenas empresas locais ainda costumam controlar seus produtos, servicos e contatos por meio de anotacoes em papel ou mensagens espalhadas em aplicativos. Isso dificulta a atualizacao das informacoes, a organizacao dos precos e a comunicacao das iniciativas que aproximam a empresa da comunidade.

## Objetivo do aplicativo
O objetivo do Mercadinho Comunitario e oferecer um controle digital simples para cadastro, consulta, edicao e remocao de produtos ou servicos. O aplicativo tambem registra como cada item contribui para a comunidade local, valorizando a relacao entre empresa, clientes e fornecedores do bairro.

## Funcionalidades implementadas
- Listagem de produtos e servicos cadastrados.
- Cadastro de novos produtos ou servicos.
- Edicao de informacoes ja cadastradas.
- Remocao de registros.
- Registro de nome, descricao, categoria, preco, contato e acao comunitaria.
- Populacao inicial com exemplos para demonstracao.
- Persistencia local dos dados em SQLite.

## Integracao com a comunidade local
Cada cadastro possui um campo especifico chamado acao comunitaria. Nele a empresa pode registrar informacoes como apoio a produtores locais, descontos sociais, entregas para moradores com mobilidade reduzida ou qualquer iniciativa que fortalece o relacionamento com a comunidade.

## Beneficios para a empresa
- Reduz a dependencia de controles manuais.
- Facilita a atualizacao de produtos, servicos e precos.
- Mantem as informacoes organizadas em um unico aplicativo.
- Ajuda a empresa a comunicar suas iniciativas comunitarias.
- Apoia a tomada de decisao a partir de dados mais claros sobre a oferta atual.

## Solucoes tecnicas adotadas
O projeto foi desenvolvido como aplicativo Android nativo em Kotlin, utilizando interface imperativa com Activities e arquivos XML de layout. Essa abordagem foi escolhida por ser direta, simples de manter e adequada ao escopo da aplicacao.

A tela principal utiliza RecyclerView para exibir os registros cadastrados. A tela de formulario permite cadastrar ou editar um item, reutilizando a mesma Activity para os dois fluxos. A persistencia dos dados foi implementada com SQLiteOpenHelper, recurso nativo do Android adequado para armazenamento local estruturado.

## Arquitetura do projeto
- MainActivity: controla a tela de listagem e as acoes de editar, excluir e cadastrar.
- FormActivity: controla o formulario de cadastro e edicao.
- Produto: modelo de dados da aplicacao.
- ProdutoAdapter: adaptador do RecyclerView responsavel por renderizar cada item da lista.
- ProdutoRepository: camada responsavel pelo acesso ao banco SQLite, incluindo criar tabela, listar, buscar, adicionar, atualizar e remover registros.

## Componentes de interface utilizados
- LinearLayout para organizacao vertical das telas.
- ScrollView para permitir rolagem no formulario em telas menores.
- TextView para titulos, descricoes e informacoes dos itens.
- EditText para entrada de dados.
- Button para acoes do usuario.
- RecyclerView para listagem dinamica dos produtos e servicos.

## Persistencia dos dados
A persistencia foi feita com SQLite, criando a tabela produtos_servicos com os campos id, nome, descricao, categoria, preco, contato e acao_comunidade. Essa escolha garante que os dados continuem salvos mesmo apos fechar o aplicativo.

## Conclusao
O Mercadinho Comunitario atende aos requisitos propostos ao oferecer um CRUD funcional de produtos e servicos, persistencia local e um foco claro na integracao da empresa com a comunidade. A solucao e simples, objetiva e aplicavel a pequenos negocios que desejam iniciar um controle digital de suas atividades.
