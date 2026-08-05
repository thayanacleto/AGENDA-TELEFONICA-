
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Contatos> agenda = new ArrayList<>();

        System.out.println("--- AGENDA TELEFÔNICA ---");

        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("Menu: ");
            System.out.println("1 - Adicionar contato");
            System.out.println("2- Listar contatos");
            System.out.println("3- Buscar contato");
            System.out.println("4- Remover contato");
            System.out.println("5- Editar contato");
            System.out.println("0- Sair");

            System.out.println("Digite o número da opção desejada: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.println("Digite o nome do contato: ");
                    String nome = sc.nextLine();
                    System.out.println("Digite o número do contato: ");
                    Long numero = sc.nextLong();
                    agenda.add(new Contatos(nome, numero));
                    System.out.println("Contato adicionado com sucesso!");
                }

                case 2 -> {
                    for (Contatos c : agenda) {
                        System.out.println(c.getNome() + " - " + c.getNumero());
                    }
                }

                case 3 -> {
                    System.out.println("Digite o nome que deseja buscar: ");
                    String nomeBusca = sc.nextLine();

                    for (Contatos c : agenda) {
                        if (c.getNome().equalsIgnoreCase(nomeBusca)) {
                            System.out.println("Contato encontrado: " + c.getNome() + " - " + c.getNumero());
                        }
                    }
                }

                case 4 -> {
                    System.out.println("Digite o nome do contato que deseja remover: ");
                    String nomeRemover = sc.nextLine();

                    Contatos contatoRemover = null;

                    for (Contatos c : agenda) {
                        if (c.getNome().equalsIgnoreCase(nomeRemover)) {
                            contatoRemover = c;
                        }
                    }

                    if (contatoRemover != null) {
                        agenda.remove(contatoRemover);
                        System.out.println("Contato removido com sucesso!");
                    } else {
                        System.out.println("Contato não encontrado!");
                    }
                }

                case 5 -> {
                    System.out.println("Digite o nome do contato que deseja alterar as informações: ");
                    String info = sc.nextLine();

                    Contatos contatoAlterar = null;

                    for (Contatos c : agenda) {
                        if (c.getNome().equalsIgnoreCase(info)) {
                            contatoAlterar = c;
                        }
                    }

                    if (contatoAlterar != null) {
                        System.out.println("Digite o que quer alterar no contato");
                        System.out.println("1 - Alterar nome");
                        System.out.println("2 - Alterar número");
                        System.out.println("3 - Alterar ambos");

                        int escolha = sc.nextInt();
                        sc.nextLine();

                        switch (escolha) {
                            case 1 -> {
                                System.out.println("Digite o novo nome: ");
                                String nomeAlterar = sc.nextLine().trim();
                                contatoAlterar.setNome(nomeAlterar);
                                System.out.println("O nome foi alterado com sucesso! ");
                            }
                            case 2 -> {
                                System.out.println("Digite o novo número: ");
                                Long numeroAlterar = sc.nextLong();

                                contatoAlterar.setNumero(numeroAlterar);
                                System.out.println("O numero foi alterado com sucesso! ");

                            }

                            case 3 -> {
                                System.out.println("Digite o novo nome: ");
                                String nomeAltera = sc.nextLine().trim();
                                contatoAlterar.setNome(nomeAltera);

                                System.out.println("Digite o novo número: ");
                                Long numeroAltera = sc.nextLong();
                                contatoAlterar.setNumero(numeroAltera);
                                System.out.println("O nome e o numero foram alterados com sucesso! ");

                            }
                            case 0 -> System.out.println("Você saiu da agenda. ");
                        }
                    }

                }

            }

            

        }
        sc.close();
    }

}
