# language: pt

Funcionalidade: Testes de Desempenho da Plataforma LearnWorlds

    @Desempenho
    Cenário: Página inicial demora a carregar
        Given que acesso a URL principal da plataforma LearnWorlds
        When a pagina for carregada
        Then todos os elementos visuais devem aparecer em ate 3 segundos
        And nao deve haver travamentos ou carregamento parcial
    
    @Desempenho
    Cenário: Navegação entre menus apresenta lentidão
        Given que estou na plataforma LearnWorlds
        When clico em um menu principal como "Courses" ou "About me"
        Then a nova pagina deve ser exibida em no maximo 3 segundos
        And os botoes devem estar interativos imediatamente

    @Desempenho
    Cenário: Plataforma lenta com muitos acessos
        Given que estou acessando a plataforma entre 18h e 22h
        When navego entre diferentes secoes
        Then o tempo de resposta deve permanecer abaixo de 4 segundos
        And nao deve ocorrer erro de timeout ou travamento de tela

    @Desempenho
    Cenário: Video aula demora para carregar
        Given que estou em um curso da plataforma LearnWorlds
        When clico para assistir uma video aula
        Then o player deve iniciar o video em ate 2 segundos
        And o video deve ser reproduzido sem travar
