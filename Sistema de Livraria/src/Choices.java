public enum Choices {

    BOOKS_OPTIONS(
            """
                    ||||||||||||||||||||||||||||||||||||||
                    ||Esses são nossos livros no momento||
                    ||||||||||||||||||||||||||||||||||||||
            """
    ),
    BOOKS_REGISTER(
            """
                    |||||||||||||||||||||||||||||||||||||
                    ||    CADASTRANDO UM NOVO LIVRO    ||
                    |||||||||||||||||||||||||||||||||||||
            """
    ),
    CLIENT_REGISTER(
            """
                    |||||||||||||||||||||||||||||||||||||
                    ||   CADASTRANDO UM NOVO CLIENTE   ||
                    |||||||||||||||||||||||||||||||||||||
            """
    ),

    ;

    private String name;

    Choices(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}
