void main() {

    List<Livro> livros = new ArrayList<>();
    List<Autor> autores = new ArrayList<>();
    List<Emprestimo> emprestimos = new ArrayList<>();
    List<Cliente> clientes = new ArrayList<>();

    Autor novoAutor = new Autor(1,"Daniel Battisti", LocalDate.now());
    Livro novoLivro = new Livro(1,"Livro de Teste", novoAutor,"Terror",true,LocalDate.now(),LocalDate.now());
    Cliente novoCliente = new Cliente(1,"Daniel","daniel@hotmail.com");
    clientes.add(novoCliente);
    livros.add(novoLivro);

    Biblioteca biblioteca = new Biblioteca(livros, autores, emprestimos);

    int op;

     do{

        for (Info info : Info.values()) {
            System.out.println(info.getName());
        }

        Scanner leitura = new Scanner(System.in);

        op =  leitura.nextInt();

        switch (op) {


            case 1 -> {

                if (biblioteca.getLivros().isEmpty()) {
                    System.out.println("\nNenhum livro encontrado\n");
                    break;
                }

                System.out.println(Choices.BOOKS_OPTIONS.getName());

                for (Livro livro : biblioteca.getLivros()) {

                    if (!livro.isDisponivel()) {
                        continue;
                    }

                    System.out.println("--------------------------------\n");
                    System.out.println("| id: " + livro.getId() + " | titulo: " + livro.getTitulo() + " | Autor: " + livro.getAutor().getNome() + " |\n");
                }
                System.out.println("--------------------------------\n");
                break;
            }

            case 2 -> {

                System.out.println(Choices.BOOKS_REGISTER.getName());

                System.out.println("Insira o titulo do livro: ");
                Scanner scanner = new Scanner(System.in);
                String scannerTitulo = scanner.nextLine();


                System.out.println("\nInsira o nome do autor: ");
                scanner = new Scanner(System.in);
                String scannerAutor = scanner.nextLine();

                boolean exist = autores.stream().anyMatch(a -> a.getNome().equalsIgnoreCase(scannerAutor));

                if(!exist) {
                    System.out.println("Insira a data de nascimento do autor (dd/mm/yyyy): ");
                    scanner = new Scanner(System.in);

                    String[] scannerDate = scanner.nextLine().split("/");

                    LocalDate dataNascimento = LocalDate.of(Integer.parseInt(scannerDate[2]), Integer.parseInt(scannerDate[1]), Integer.parseInt(scannerDate[0]));

                    Autor autorRegister = new Autor(autores.size() + 1, scannerAutor, dataNascimento);

                    autores.add(autorRegister);

                    System.out.println("\nAutor cadastrado com sucesso");
                }

                System.out.println("\nInsira o nome do genero do livro: ");
                scanner = new Scanner(System.in);
                String scannerGenero = scanner.nextLine();

                for(Autor autor : autores) {
                    if(autor.getNome().equals(scannerAutor)) {
                        Livro livro = new Livro(livros.size() + 1, scannerTitulo, autor, scannerGenero, true, LocalDate.now(), LocalDate.now());
                        livros.add(livro);
                    }
                }


                System.out.println("\n Livro cadastrado com sucesso\n");
                break;
            }

            case 3 -> {

                System.out.println(Choices.CLIENT_REGISTER.getName());

                System.out.println("\nInsira o nome do cliente: ");
                Scanner scanner = new Scanner(System.in);
                String scannerName = scanner.nextLine();

                System.out.println("\nInsira o nome do email do cliente: ");
                scanner = new Scanner(System.in);
                String scannerEmail = scanner.nextLine();

                Cliente cliente = new Cliente(clientes.size() + 1, scannerName, scannerEmail);

                clientes.add(cliente);

                System.out.println("\n Cliente cadastrado com sucesso\n");
                break;

            }

            case 4 -> {

                if (emprestimos.isEmpty()) {
                    System.out.println("\nNenhum emprestimo encontrado");
                    break;
                }

                for (Emprestimo emprestimo : emprestimos) {
                    System.out.println("""
                            -------------------------------------------
                            \nLivro:\s""" + emprestimo.getLivro().getTitulo() + """
                            \nCliente:\s""" + emprestimo.getNomeCliente().getNome() + """
                            \nData do empréstimo:\s""" + emprestimo.getDataEmprestimo() + """
                            \nData da devolução prevista:\s""" + emprestimo.getDataDevolucao() + """
                            \n
                            """);
                }

            }

            case 5 -> {

                if (clientes.isEmpty()) {
                    System.out.println("\nNenhum cliente encontrado");
                }

                for (Cliente cliente : clientes) {

                    System.out.println("""
                            -------------------------------------------
                            \nid:\s""" + cliente.getId() + """
                            \nCliente:\s""" + cliente.getNome() + """
                            \nEmail do cliente:\s""" + cliente.getEmail() + """
                            \n
                            """);
                    break;
                }
            }

            case 6 -> {

                for (Cliente cliente : clientes) {
                    System.out.println("""
                            Nome:\s""" + cliente.getNome() + """
                             id:\s""" + cliente.getId() + """
                            \n""");
                }

                System.out.println("\n Digite o Id do cliente que gostaria de estar verificando: ");

                Scanner scanner = new Scanner(System.in);
                int scannerOp = scanner.nextInt();

                for (Emprestimo emprestimo : emprestimos) {
                    if (emprestimo.getId() == scannerOp) {

                        System.out.println("""
                                -------------------------------------------
                                \nLivro:\s""" + emprestimo.getLivro().getTitulo() + """
                                \nCliente:\s""" + emprestimo.getNomeCliente().getNome() + """
                                \nData do empréstimo:\s""" + emprestimo.getDataEmprestimo() + """
                                \nData da devolução prevista:\s""" + emprestimo.getDataDevolucao() + """
                                \n
                                """);

                    }
                }
            }

            case 7 ->{

                int countQuantity = 0;

                System.out.println("\nDigite o nome do livro que deseja buscar: ");

                Scanner scanner = new Scanner(System.in);
                String scannerName = scanner.nextLine();

                for(Livro livro : livros) {

                    if (livro.getTitulo().equals(scannerName)) {
                        countQuantity += 1;
                        System.out.println("Livro encontrado com sucesso:");
                        System.out.println(livro.getId());
                    }
                }System.out.println("Numero de exemplares encontados do livro "+ scannerName + " : " + countQuantity);

            }

            case 8 ->{

                System.out.println("\nDigite o nome do autor que deseja buscar: ");

                Scanner scanner = new Scanner(System.in);
                String scannerName = scanner.nextLine();

                for(Livro livro : livros) {

                    if (livro.getAutor().getNome().equals(scannerName)) {
                        System.out.println("Livro encontrado com sucesso:");
                        System.out.println(livro.getId() + " | " +  livro.getAutor().getNome() + " | " + livro.getTitulo() + " | " + livro.getDataCadastro() + "\n");
                    }
                }

            }

            case 9 ->{

                System.out.println("Digite o genero que deseja buscar: ");
                Scanner scanner = new Scanner(System.in);
                String scannerName = scanner.nextLine();

                for( Livro livro : livros) {
                    if (livro.getGenero().equals(scannerName)) {
                        System.out.println("Livro encontrado com sucesso: \n");
                        System.out.println("|" + livro.getId() + "|" + livro.getTitulo() + "|" + livro.getAutor().getNome() + "\n");
                    }
                }
                System.out.println("Busca feita!\n");

            }

            case 10 ->{

                System.out.println("Por order crescente digite 1 caso contrário digite 2");

                Scanner scanner = new Scanner(System.in);
                String scannerName = scanner.nextLine();

                if(!scannerName.equals("1") && !scannerName.equals("2")) {
                    do {
                        System.out.println("Desculpe, parece que sua resposta não foi válida!");

                        System.out.println("Por order crescente digite 1 caso contrário digite 2");

                        scanner = new Scanner(System.in);
                        scannerName = scanner.nextLine();

                    } while (!scannerName.equals("1") && scannerName.equals("2"));
                }

                if(scannerName.equals("1")){
                    livros.sort(Comparator.comparing(Livro::getDataCadastro).reversed());

                    for (Livro livro : livros) {
                        System.out.println("--------------------------------\n");
                        System.out.println("| id: " + livro.getId() + " | titulo: " + livro.getTitulo() + " | Autor: " + livro.getAutor().getNome() + " | " + livro.getDataCadastro() + " |\n");
                    }

                }else{
                    livros.sort(Comparator.comparing(Livro::getDataCadastro));

                    for (Livro livro : livros) {
                        System.out.println("--------------------------------\n");
                        System.out.println("| id: " + livro.getId() + " | titulo: " + livro.getTitulo() + " | Autor: " + livro.getAutor().getNome() + " | " + livro.getDataCadastro() + " |\n");
                    }
                }

            }

            case 11 ->{
                System.out.println("Insira qual o id do livro que você gostaria de estar fazendo o emprestimo: ");

                Scanner scanner = new Scanner(System.in);
                int scannerIndx = scanner.nextInt() - 1;

                if (scannerIndx < 0 || scannerIndx >  livros.size()) {
                    System.out.println("\n Esse livro parece não existir, tente novamente\n");
                    break;
                }

                System.out.println("Insira qual o nome do usuario que você gostaria de estar fazendo o emprestimo: ");

                scanner = new Scanner(System.in);
                String scannerName = scanner.nextLine();

                boolean exist = clientes.stream().anyMatch(a -> a.getNome().equalsIgnoreCase(scannerName));

                if (!exist) {
                    System.out.println("\n Esse usuario parece não existir, tente novamente\n");
                    break;
                }

                Cliente clienteCadastro = clientes.stream().filter(a -> a.getNome().equals(scannerName)).findFirst().orElse(null);

                assert clienteCadastro != null;
                Emprestimo emprestimo = new Emprestimo(emprestimos.size() + 1, livros.get(scannerIndx), clientes.get(clienteCadastro.getId() - 1),LocalDate.now(),LocalDate.now());

                livros.get(scannerIndx).setDisponivel(false);

                System.out.println("\n Emprestimo efetuado com sucesso!");

                emprestimos.add(emprestimo);

                break;
            }

            default -> {
                System.out.println("Até logo! :)\n");
                break;
            }
        }
    }while(op >= 0 && op <= 11);
}
