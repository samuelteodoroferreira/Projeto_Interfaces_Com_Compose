### Gerenciador de Contas (Trabalho Final)

Este é um aplicativo Android desenvolvido para a disciplina de Interfaces Gráficas em Aplicações para Dispositivos Móveis. O objetivo principal é oferecer uma ferramenta simples e funcional para o controle financeiro pessoal, permitindo gerenciar contas a pagar e a receber diretamente no celular.

O projeto foi construído utilizando Kotlin com Jetpack Compose para uma interface moderna, e Room (SQLite) para garantir que os dados não sejam perdidos ao fechar o app.

### Funcionalidades

O app funciona como um livro de caixa digital, onde você tem controle total sobre suas movimentações:

    Gestão Completa: Cadastre, edite ou exclua receitas (entradas) e despesas (saídas).

    Detalhamento: Cada conta possui descrição, valor, data de vencimento/recebimento, status (pago ou pendente) e categoria.

    Dashboard Financeiro: * Saldo: Soma apenas do que já foi efetivamente pago ou recebido.

        Previsão: Cálculo total de tudo que está lançado (pago ou não), ideal para planejar o final do mês.

    Feedback Visual: Sistema de cores e ícones que facilitam a identificação:

        🟢 Verde: Receitas.

        🔴 Vermelho: Despesas.

        👍/👎 Ícones: Indicam rapidamente se a conta já foi liquidada.

    Persistência Local: Seus dados ficam salvos no banco de dados interno do aparelho.

### Como rodar o projeto

    Certifique-se de ter o Android Studio instalado.

    Clone ou baixe o repositório e abra-o no Studio.

    Aguarde o Gradle Sync terminar (o projeto baixará as dependências automaticamente).

    Conecte um dispositivo físico ou inicie um emulador (Recomendado: Android 8.0 Oreo / API 26 ou superior).

    Pressione Shift + F10 ou o botão de Run.


### Organização do Código

A estrutura foi pensada para separar bem a lógica de interface da lógica de dados:

    ui/: Contém as telas (Lista e Formulário), o tema (Material 3) e componentes reutilizáveis.

    data/: Toda a parte de dados. Aqui estão as entidades do banco, o DAO (Data Access Object) e o repositório (Datasource).

    utils/: Extensões úteis para formatar moedas, datas e realizar cálculos matemáticos.


### Detalhes das Telas
Lista de Contas

É a tela inicial. Ela ordena as contas por data e exibe o resumo financeiro no rodapé. Se a lista estiver vazia, o app exibe uma mensagem amigável orientando como adicionar o primeiro registro.
Formulário de Cadastro/Edição

Uma tela intuitiva com validações de campo.

    Data: Abre um calendário nativo (DatePicker) para facilitar a escolha.

    Validação: O app impede salvar campos vazios ou valores inválidos, evitando erros no banco de dados.

    Edição/Exclusão: Ao tocar em um item da lista, você entra no modo de edição, onde também é possível excluir o registro.


### Tecnologias Utilizadas
Ferramenta	Descrição

Kotlin	Linguagem base do projeto.

Jetpack Compose	Toolkit moderno para construção de UI nativa.

Room / SQLite	Biblioteca de persistência para salvar os dados localmente.

Navigation Compose	Gerenciamento de rotas e troca de telas.

Material 3	Padrão de design para componentes visuais.

### Projeto_Interfaces_Com_Compose

### Aluno: Samuel Teodoro Ferreira
