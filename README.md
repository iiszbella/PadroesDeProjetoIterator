Atividade da disciplina de Padrões de Projeto – Iterator  
O projeto desenvolvido aplica o padrão Iterator em um cenário de e-commerce, simulando a navegação em um catálogo de produtos. 
A ideia central é demonstrar como o Iterator permite percorrer coleções sem expor sua estrutura interna, oferecendo uma interface uniforme para acessar os elementos.

No modelo proposto, a classe Catalogo funciona como a coleção principal, armazenando os produtos e fornecendo o método iterator(). 
A classe Produto representa os itens individuais do catálogo, com atributos como nome e disponibilidade em estoque. 
Já a classe Filtro atua como cliente, utilizando o Iterator para aplicar regras de negócio, como listar apenas os produtos disponíveis.

Escolhi o cenário de e-commerce porque ele reflete bem a lógica do Iterator: o cliente deseja apenas consultar os produtos disponíveis, enquanto o sistema precisa percorrer a coleção de forma transparente. 
O uso do Iterator torna o código mais organizado, reduz o acoplamento entre classes e garante que o sistema seja flexível e fácil de manter.

Diagrama UML - https://drive.google.com/file/d/18rLPKlcqowW6ADEOerWRZoh1AM-V428z/view?usp=sharing
