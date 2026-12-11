# library-manager

## Autor

1. Autor com livro cadastrado não pode ser excluído

## Livro

1. Livro só pode ser cadastrado com autor existente
2. ISBN é opcional, mas se informado não pode se repetir (no cadastro e na edição)
3. ISBN em branco é salvo como vazio (null)
4. Livro com exemplar cadastrado não pode ser excluído

## Exemplar

1. Exemplar só pode ser cadastrado com livro existente
2. Número de registro do exemplar não pode se repetir (no cadastro e na edição)
3. Exemplar é sempre cadastrado como ativo
4. Exclusão é soft delete: o exemplar é desativado em vez de apagado, para manter o histórico dele
5. Exemplar emprestado não pode ser desativado; primeiro o livro deve ser devolvido

## Leitor

1. Email e CPF não podem se repetir
2. Email é salvo em minúsculo e sem espaços
3. Leitor é sempre cadastrado como ativo
4. Exclusão é soft delete: o leitor é desativado em vez de apagado
5. Leitor com empréstimo ativo não pode ser desativado

## Empréstimo

1. Leitor inativo não pode pegar empréstimo
2. Leitor tem um limite de 3 empréstimos ativos
3. Leitor com empréstimo atrasado não pode pegar outro
4. Exemplar inativo ou já emprestado não pode ser emprestado
5. loanDate: se não for informada, usa hoje; no máximo 3 dias no passado
